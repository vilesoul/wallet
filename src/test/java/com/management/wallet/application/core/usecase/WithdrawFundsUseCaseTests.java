package com.management.wallet.application.core.usecase;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import com.management.wallet.application.core.common.utils.Utils;
import com.management.wallet.application.core.domain.LedgerEntry;
import com.management.wallet.application.core.domain.Wallet;
import com.management.wallet.application.core.domain.exception.InsufficientBalanceException;
import com.management.wallet.application.core.domain.exception.ValueLessThanZeroException;
import com.management.wallet.application.ports.out.CreateLedgeEntrieOutputPort;
import com.management.wallet.application.ports.out.CreateWalletOutputPort;
import com.management.wallet.application.ports.out.GetWalletOutputPort;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class WithdrawFundsUseCaseTests {

    @Mock
    private CreateWalletOutputPort createWalletOutputPort;

    @Mock
    private CreateLedgeEntrieOutputPort createLedgeEntrieOutputPort;

    @Mock
    private GetWalletOutputPort getWalletOutputPort;

    @InjectMocks
    private WithdrawFundsUseCase withdrawFundsUseCase;

    @Test
    @DisplayName("Should withdraw funds successfully when all conditions are met")
    void shouldWithdrawFundsSuccessfully() {
        UUID walletId = UUID.randomUUID();
        BigDecimal amount = BigDecimal.valueOf(50);

        Wallet wallet = new Wallet();
        wallet.setId(walletId);
        wallet.setBalance(BigDecimal.valueOf(100));

        LedgerEntry ledgerEntry = new LedgerEntry();

        try (MockedStatic<Utils> utilsMock = mockStatic(Utils.class)) {
            utilsMock.when(() -> Utils.getWallet(walletId, getWalletOutputPort))
                    .thenReturn(wallet);
            utilsMock.when(() -> Utils.toLedgeEntrie(wallet, "Withdraw", LedgerEntry.EntryType.WITHDRAW))
                    .thenReturn(ledgerEntry);

            withdrawFundsUseCase.withdraw(walletId, amount);
        }

        assertEquals(BigDecimal.valueOf(50), wallet.getBalance());
        assertNotNull(wallet.getUpdatedAt());

        verify(createWalletOutputPort).create(wallet);
        verify(createLedgeEntrieOutputPort).create(ledgerEntry);
    }

    @Test
    @DisplayName("Should throw ValueLessThanZeroException when amount is zero or negative")
    void shouldThrowValueLessThanZeroExceptionWhenAmountInvalid() {
        UUID walletId = UUID.randomUUID();

        assertThrows(ValueLessThanZeroException.class,
                () -> withdrawFundsUseCase.withdraw(walletId, BigDecimal.ZERO));

        assertThrows(ValueLessThanZeroException.class,
                () -> withdrawFundsUseCase.withdraw(walletId, BigDecimal.valueOf(-10)));

        verifyNoInteractions(createWalletOutputPort);
        verifyNoInteractions(createLedgeEntrieOutputPort);
    }

    @Test
    @DisplayName("Should throw InsufficientBalanceException when wallet balance is zero or less")
    void shouldThrowInsufficientBalanceWhenBalanceZeroOrLess() {
        UUID walletId = UUID.randomUUID();

        Wallet wallet = new Wallet();
        wallet.setBalance(BigDecimal.ZERO);

        try (MockedStatic<Utils> utilsMock = mockStatic(Utils.class)) {
            utilsMock.when(() -> Utils.getWallet(walletId, getWalletOutputPort))
                    .thenReturn(wallet);

            assertThrows(InsufficientBalanceException.class,
                    () -> withdrawFundsUseCase.withdraw(walletId, BigDecimal.TEN));
        }

        verifyNoInteractions(createWalletOutputPort);
        verifyNoInteractions(createLedgeEntrieOutputPort);
    }

    @Test
    @DisplayName("Should throw InsufficientBalanceException when amount is greater than wallet balance")
    void shouldThrowInsufficientBalanceWhenAmountGreaterThanBalance() {
        UUID walletId = UUID.randomUUID();

        Wallet wallet = new Wallet();
        wallet.setBalance(BigDecimal.valueOf(50));

        try (MockedStatic<Utils> utilsMock = mockStatic(Utils.class)) {
            utilsMock.when(() -> Utils.getWallet(walletId, getWalletOutputPort))
                    .thenReturn(wallet);

            assertThrows(InsufficientBalanceException.class,
                    () -> withdrawFundsUseCase.withdraw(walletId, BigDecimal.valueOf(100)));
        }

        verifyNoInteractions(createWalletOutputPort);
        verifyNoInteractions(createLedgeEntrieOutputPort);
    }
}

