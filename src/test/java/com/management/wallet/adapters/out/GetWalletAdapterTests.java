package com.management.wallet.adapters.out;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Optional;
import java.util.UUID;

import com.management.wallet.adapters.out.repository.WalletRepository;
import com.management.wallet.adapters.out.repository.entity.WalletEntity;
import com.management.wallet.adapters.out.repository.mapper.WalletEntityMapper;
import com.management.wallet.application.core.domain.Wallet;
import com.management.wallet.application.core.domain.exception.WalletNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class GetWalletAdapterTests {

    @Mock
    private WalletRepository walletRepository;

    @Mock
    private WalletEntityMapper walletEntityMapper;

    @InjectMocks
    private GetWalletAdapter getWalletAdapter;

    private UUID walletId;

    @BeforeEach
    @DisplayName("Initialize mocks before each test")
    void setUp() {
        MockitoAnnotations.openMocks(this);
        walletId = UUID.randomUUID();
    }

    @Test
    @DisplayName("Should return Wallet when wallet exists in repository")
    void shouldReturnWalletWhenWalletExists() {
        // Arrange
        WalletEntity walletEntity = new WalletEntity();
        Wallet expectedWallet = new Wallet();

        when(walletRepository.findById(walletId)).thenReturn(Optional.of(walletEntity));
        when(walletEntityMapper.toWalletObj(walletEntity)).thenReturn(expectedWallet);

        // Act
        Wallet result = getWalletAdapter.findById(walletId);

        // Assert
        assertNotNull(result);
        assertSame(expectedWallet, result);

        verify(walletRepository, times(1)).findById(walletId);
        verify(walletEntityMapper, times(1)).toWalletObj(walletEntity);
    }

    @Test
    @DisplayName("Should throw WalletNotFoundException when wallet does not exist in repository")
    void shouldThrowWalletNotFoundExceptionWhenWalletDoesNotExist() {
        // Arrange
        when(walletRepository.findById(walletId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(WalletNotFoundException.class, () -> getWalletAdapter.findById(walletId));

        verify(walletRepository, times(1)).findById(walletId);
        verifyNoInteractions(walletEntityMapper);
    }
}

