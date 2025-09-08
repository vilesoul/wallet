package com.management.wallet.application.core.usecase;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;

import com.management.wallet.application.core.common.utils.Utils;
import com.management.wallet.application.core.domain.LedgerEntry;
import com.management.wallet.application.core.domain.Wallet;
import com.management.wallet.application.core.domain.exception.WalletNotFoundException;
import com.management.wallet.application.ports.out.CreateLedgeEntrieOutputPort;
import com.management.wallet.application.ports.out.CreateWalletOutputPort;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import com.management.wallet.application.core.domain.exception.ValueLessThanZeroException;

@ExtendWith(MockitoExtension.class)
class CreateWalletUseCaseTests {

    @Mock
    private CreateWalletOutputPort createWalletOutputPort;

    @Mock
    private CreateLedgeEntrieOutputPort createLedgeEntrieOutputPort;

    @InjectMocks
    private CreateWalletUseCase createWalletUseCase;

    @Test
    @DisplayName("Should successfully create a wallet when the balance is positive.")
    void shouldCreateWalletSuccessfully() {
        // Arrange
        Wallet wallet = new Wallet();
        wallet.setBalance(BigDecimal.valueOf(100));

        LedgerEntry ledgerEntryMock = new LedgerEntry();
        // Mock do método estático Utils.toLedgeEntrie
        try (var mocked = mockStatic(Utils.class)) {
            mocked.when(() -> Utils.toLedgeEntrie(wallet, "New", LedgerEntry.EntryType.NEW))
                    .thenReturn(ledgerEntryMock);

            // Act
            createWalletUseCase.create(wallet);

            // Assert
            assertNotNull(wallet.getId());
            assertNotNull(wallet.getCreatedAt());
            assertTrue(wallet.getActive());

            verify(createWalletOutputPort, times(1)).create(wallet);
            verify(createLedgeEntrieOutputPort, times(1)).create(ledgerEntryMock);
        }
    }

    @Test
    @DisplayName("Should throw ValueLessThanZeroException when balance is zero or negative")
    void shouldThrowExceptionWhenBalanceIsZeroOrNegative() {
        Wallet wallet = new Wallet();
        wallet.setBalance(BigDecimal.ZERO);

        assertThrows(ValueLessThanZeroException.class, () -> createWalletUseCase.create(wallet));

        verifyNoInteractions(createWalletOutputPort);
        verifyNoInteractions(createLedgeEntrieOutputPort);
    }

    @Test
    @DisplayName("Should throw WalletNotFoundException when Utils.toLedgeEntrie returns null")
    void shouldThrowWalletNotFoundExceptionWhenLedgerEntryIsNull() {
        Wallet wallet = new Wallet();
        wallet.setBalance(BigDecimal.valueOf(50));

        try (var mocked = mockStatic(Utils.class)) {
            mocked.when(() -> Utils.toLedgeEntrie(wallet, "New", LedgerEntry.EntryType.NEW))
                    .thenReturn(null);

            assertThrows(WalletNotFoundException.class, () -> createWalletUseCase.create(wallet));

            verify(createWalletOutputPort, times(1)).create(wallet);
            verifyNoInteractions(createLedgeEntrieOutputPort);
        }
    }
}
