package com.management.wallet.application.core.usecase;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.UUID;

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
class GetWalletUseCaseTests {

    @Mock
    private GetWalletOutputPort getWalletOutputPort;

    @InjectMocks
    private GetWalletUseCase getWalletUseCase;

    @Test
    @DisplayName("Should return wallet when found")
    void shouldReturnWalletWhenFound() {
        // Arrange
        UUID walletId = UUID.randomUUID();
        Wallet wallet = new Wallet();
        wallet.setId(walletId);
        wallet.setOwner("Test Wallet");

        when(getWalletOutputPort.findById(walletId)).thenReturn(wallet);

        // Act
        Wallet result = getWalletUseCase.findById(walletId);

        // Assert
        assertNotNull(result);
        assertEquals(walletId, result.getId());
        assertEquals("Test Wallet", result.getOwner());
        verify(getWalletOutputPort, times(1)).findById(walletId);
    }

    @Test
    @DisplayName("Should throw WalletNotFoundException when wallet is not found")
    void shouldThrowWalletNotFoundExceptionWhenNotFound() {
        // Arrange
        UUID walletId = UUID.randomUUID();
        when(getWalletOutputPort.findById(walletId)).thenReturn(null);

        // Act & Assert
        assertThrows(WalletNotFoundException.class, () -> getWalletUseCase.findById(walletId));
        verify(getWalletOutputPort, times(1)).findById(walletId);
    }
}

