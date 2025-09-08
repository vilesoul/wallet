package com.management.wallet.application.core.usecase;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.util.UUID;

import com.management.wallet.application.core.common.utils.Utils;
import com.management.wallet.application.core.domain.LedgerEntry;
import com.management.wallet.application.core.domain.Wallet;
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
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class DepositFundsUseCaseTests {

    @Mock
    private CreateWalletOutputPort createWalletOutputPort;

    @Mock
    private CreateLedgeEntrieOutputPort createLedgeEntrieOutputPort;

    @Mock
    private GetWalletOutputPort getWalletOutputPort;

    @InjectMocks
    private DepositFundsUseCase depositFundsUseCase;

    @Test
    @DisplayName("Should deposit funds successfully when amount is positive")
    void shouldDepositFundsSuccessfully() {
        // Arrange
        UUID walletId = UUID.randomUUID();
        Wallet wallet = new Wallet();
        wallet.setId(walletId);
        wallet.setBalance(BigDecimal.valueOf(100));

        LedgerEntry ledgerEntryMock = new LedgerEntry();

        when(getWalletOutputPort.findById(walletId)).thenReturn(wallet);

        try (var mocked = mockStatic(Utils.class)) {
            mocked.when(() -> Utils.toLedgeEntrie(wallet, "Deposit", LedgerEntry.EntryType.DEPOSIT))
                    .thenReturn(ledgerEntryMock);

            // Act
            depositFundsUseCase.deposit(walletId, BigDecimal.valueOf(50));

            // Assert
            assertEquals(BigDecimal.valueOf(150), wallet.getBalance());
            assertNotNull(wallet.getUpdatedAt());

            verify(createWalletOutputPort, times(1)).create(wallet);
            verify(createLedgeEntrieOutputPort, times(1)).create(ledgerEntryMock);
        }
    }

    @Test
    @DisplayName("Should throw ValueLessThanZeroException when amount is zero or negative")
    void shouldThrowExceptionWhenAmountIsZeroOrNegative() {
        UUID walletId = UUID.randomUUID();

        assertThrows(ValueLessThanZeroException.class,
                () -> depositFundsUseCase.deposit(walletId, BigDecimal.ZERO));

        verifyNoInteractions(getWalletOutputPort);
        verifyNoInteractions(createWalletOutputPort);
        verifyNoInteractions(createLedgeEntrieOutputPort);
    }

    @Test
    @DisplayName("Should throw WalletNotFoundException when wallet is not found")
    void shouldThrowWalletNotFoundExceptionWhenWalletIsNull() {
        UUID walletId = UUID.randomUUID();
        when(getWalletOutputPort.findById(walletId)).thenReturn(null);

        assertThrows(WalletNotFoundException.class,
                () -> depositFundsUseCase.deposit(walletId, BigDecimal.valueOf(10)));

        verify(getWalletOutputPort, times(1)).findById(walletId);
        verifyNoInteractions(createWalletOutputPort);
        verifyNoInteractions(createLedgeEntrieOutputPort);
    }
}
