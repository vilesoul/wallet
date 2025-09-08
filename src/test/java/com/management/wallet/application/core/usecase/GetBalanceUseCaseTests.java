package com.management.wallet.application.core.usecase;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.util.UUID;

import com.management.wallet.adapters.out.dto.Balance;
import com.management.wallet.application.core.domain.Wallet;
import com.management.wallet.application.core.domain.exception.WalletNotFoundException;
import com.management.wallet.application.ports.out.GetWalletOutputPort;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class GetBalanceUseCaseTests {

    @Mock
    private GetWalletOutputPort getWalletOutputPort;

    @InjectMocks
    private GetBalanceUseCase getBalanceUseCase;

    @Test
    @DisplayName("Should return balance when wallet exists")
    void shouldReturnBalanceWhenWalletExists() {
        // Arrange
        UUID walletId = UUID.randomUUID();
        Wallet wallet = new Wallet();
        wallet.setId(walletId);
        wallet.setBalance(BigDecimal.valueOf(250));

        when(getWalletOutputPort.findById(walletId)).thenReturn(wallet);

        // Act
        Balance result = getBalanceUseCase.findBy(walletId);

        // Assert
        assertNotNull(result);
        assertEquals(walletId, result.getId());
        assertEquals(BigDecimal.valueOf(250), result.getAmount());
        verify(getWalletOutputPort, times(1)).findById(walletId);
    }

    @Test
    @DisplayName("Should throw WalletNotFoundException when wallet does not exist")
    void shouldThrowExceptionWhenWalletDoesNotExist() {
        // Arrange
        UUID walletId = UUID.randomUUID();
        when(getWalletOutputPort.findById(walletId)).thenReturn(null);

        // Act & Assert
        assertThrows(WalletNotFoundException.class, () -> getBalanceUseCase.findBy(walletId));
        verify(getWalletOutputPort, times(1)).findById(walletId);
    }
}
