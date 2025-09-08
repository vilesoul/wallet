package com.management.wallet.application.core.usecase;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.util.UUID;

import com.management.wallet.application.core.common.utils.Utils;
import com.management.wallet.application.core.domain.LedgerEntry;
import com.management.wallet.application.core.domain.Wallet;
import com.management.wallet.application.core.domain.exception.InsufficientBalanceException;
import com.management.wallet.application.core.domain.exception.ValueLessThanZeroException;
import com.management.wallet.application.core.domain.exception.WalletNotFoundException;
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
class TransferFundsUseCaseTests {

    @Mock
    private CreateWalletOutputPort createWalletOutputPort;

    @Mock
    private CreateLedgeEntrieOutputPort createLedgeEntrieOutputPort;

    @Mock
    private GetWalletOutputPort getWalletOutputPort;

    @InjectMocks
    private TransferFundsUseCase transferFundsUseCase;

    @Test
    @DisplayName("Should transfer funds successfully when all conditions are met")
    void shouldTransferFundsSuccessfully() {
        // Arrange
        UUID sourceId = UUID.randomUUID();
        UUID targetId = UUID.randomUUID();
        BigDecimal amount = BigDecimal.valueOf(50);

        Wallet sourceWallet = new Wallet();
        sourceWallet.setId(sourceId);
        sourceWallet.setBalance(BigDecimal.valueOf(100));

        Wallet targetWallet = new Wallet();
        targetWallet.setId(targetId);
        targetWallet.setBalance(BigDecimal.valueOf(200));

        LedgerEntry ledgerSource = new LedgerEntry();
        LedgerEntry ledgerTarget = new LedgerEntry();

        try (MockedStatic<Utils> utilsMock = mockStatic(Utils.class)) {
            // Mock Utils.getWallet calls
            utilsMock.when(() -> Utils.getWallet(sourceId, getWalletOutputPort))
                    .thenReturn(sourceWallet);
            utilsMock.when(() -> Utils.getWallet(targetId, getWalletOutputPort))
                    .thenReturn(targetWallet);

            // Mock Utils.toLedgeEntrie calls
            utilsMock.when(() -> Utils.toLedgeEntrie(sourceWallet, "Transfer", LedgerEntry.EntryType.TRANSFER))
                    .thenReturn(ledgerSource);
            utilsMock.when(() -> Utils.toLedgeEntrie(targetWallet, "Transfer", LedgerEntry.EntryType.TRANSFER))
                    .thenReturn(ledgerTarget);

            // Act
            transferFundsUseCase.transfer(sourceId, targetId, amount);
        }

        // Assert
        assertEquals(BigDecimal.valueOf(50), sourceWallet.getBalance());
        assertEquals(BigDecimal.valueOf(250), targetWallet.getBalance());

        verify(createWalletOutputPort).create(sourceWallet);
        verify(createWalletOutputPort).create(targetWallet);
        verify(createLedgeEntrieOutputPort).create(ledgerSource);
        verify(createLedgeEntrieOutputPort).create(ledgerTarget);
    }


    @Test
    @DisplayName("Should throw ValueLessThanZeroException when amount is zero or negative")
    void shouldThrowValueLessThanZeroExceptionWhenAmountInvalid() {
        UUID sourceId = UUID.randomUUID();
        UUID targetId = UUID.randomUUID();

        assertThrows(ValueLessThanZeroException.class,
                () -> transferFundsUseCase.transfer(sourceId, targetId, BigDecimal.ZERO));

        assertThrows(ValueLessThanZeroException.class,
                () -> transferFundsUseCase.transfer(sourceId, targetId, BigDecimal.valueOf(-10)));
    }

    @Test
    @DisplayName("Should throw WalletNotFoundException when source or target wallet is null")
    void shouldThrowWalletNotFoundExceptionWhenWalletNotFound() {
        UUID sourceId = UUID.randomUUID();
        UUID targetId = UUID.randomUUID();

        try (MockedStatic<Utils> utilsMock = mockStatic(Utils.class)) {
            utilsMock.when(() -> Utils.getWallet(sourceId, getWalletOutputPort))
                    .thenReturn(null);
            utilsMock.when(() -> Utils.getWallet(targetId, getWalletOutputPort))
                    .thenReturn(new Wallet());

            assertThrows(WalletNotFoundException.class,
                    () -> transferFundsUseCase.transfer(sourceId, targetId, BigDecimal.TEN));
        }
    }

    @Test
    @DisplayName("Should throw InsufficientBalanceException when source wallet balance is zero or less")
    void shouldThrowInsufficientBalanceWhenBalanceZeroOrLess() {
        UUID sourceId = UUID.randomUUID();
        UUID targetId = UUID.randomUUID();

        Wallet sourceWallet = new Wallet();
        sourceWallet.setBalance(BigDecimal.ZERO);

        Wallet targetWallet = new Wallet();
        targetWallet.setBalance(BigDecimal.valueOf(100));

        try (MockedStatic<Utils> utilsMock = mockStatic(Utils.class)) {
            utilsMock.when(() -> Utils.getWallet(sourceId, getWalletOutputPort))
                    .thenReturn(sourceWallet);
            utilsMock.when(() -> Utils.getWallet(targetId, getWalletOutputPort))
                    .thenReturn(targetWallet);

            assertThrows(InsufficientBalanceException.class,
                    () -> transferFundsUseCase.transfer(sourceId, targetId, BigDecimal.TEN));
        }
    }


    @Test
    @DisplayName("Should throw InsufficientBalanceException when amount is greater than source wallet balance")
    void shouldThrowInsufficientBalanceWhenAmountGreaterThanBalance() {
        UUID sourceId = UUID.randomUUID();
        UUID targetId = UUID.randomUUID();

        Wallet sourceWallet = new Wallet();
        sourceWallet.setBalance(BigDecimal.valueOf(50));

        Wallet targetWallet = new Wallet();
        targetWallet.setBalance(BigDecimal.valueOf(100));

        try (MockedStatic<Utils> utilsMock = mockStatic(Utils.class)) {
            utilsMock.when(() -> Utils.getWallet(sourceId, getWalletOutputPort))
                    .thenReturn(sourceWallet);
            utilsMock.when(() -> Utils.getWallet(targetId, getWalletOutputPort))
                    .thenReturn(targetWallet);

            assertThrows(InsufficientBalanceException.class,
                    () -> transferFundsUseCase.transfer(sourceId, targetId, BigDecimal.valueOf(100)));
        }
    }

}

