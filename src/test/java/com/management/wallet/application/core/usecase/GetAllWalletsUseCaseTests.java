package com.management.wallet.application.core.usecase;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import com.management.wallet.application.core.domain.Wallet;
import com.management.wallet.application.core.domain.exception.WalletNotFoundException;
import com.management.wallet.application.ports.out.GetAllWalletOutputPort;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class GetAllWalletsUseCaseTests {

    @Mock
    private GetAllWalletOutputPort getAllWalletOutputPort;

    @InjectMocks
    private GetAllWalletsUseCase getAllWalletsUseCase;

    @Test
    @DisplayName("Should return all wallets when list is not empty")
    void shouldReturnAllWalletsWhenListIsNotEmpty() {
        // Arrange
        Wallet wallet1 = new Wallet();
        Wallet wallet2 = new Wallet();
        List<Wallet> wallets = Arrays.asList(wallet1, wallet2);

        when(getAllWalletOutputPort.findAll()).thenReturn(wallets);

        // Act
        List<Wallet> result = getAllWalletsUseCase.findAll();

        // Assert
        assertEquals(2, result.size());
        assertTrue(result.contains(wallet1));
        assertTrue(result.contains(wallet2));
        verify(getAllWalletOutputPort, times(1)).findAll();
    }

    @Test
    @DisplayName("Should throw WalletNotFoundException when list is empty")
    void shouldThrowExceptionWhenListIsEmpty() {
        when(getAllWalletOutputPort.findAll()).thenReturn(Collections.emptyList());

        assertThrows(WalletNotFoundException.class, () -> getAllWalletsUseCase.findAll());

        verify(getAllWalletOutputPort, times(1)).findAll();
    }

    @Test
    @DisplayName("Should throw WalletNotFoundException when list is null")
    void shouldThrowExceptionWhenListIsNull() {
        when(getAllWalletOutputPort.findAll()).thenReturn(null);

        assertThrows(WalletNotFoundException.class, () -> getAllWalletsUseCase.findAll());

        verify(getAllWalletOutputPort, times(1)).findAll();
    }
}
