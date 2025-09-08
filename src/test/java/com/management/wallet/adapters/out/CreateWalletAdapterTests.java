package com.management.wallet.adapters.out;

import static org.mockito.Mockito.*;

import java.util.UUID;

import com.management.wallet.adapters.out.repository.WalletRepository;
import com.management.wallet.adapters.out.repository.entity.WalletEntity;
import com.management.wallet.adapters.out.repository.mapper.WalletEntityMapper;
import com.management.wallet.application.core.domain.Wallet;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CreateWalletAdapterTests {

    @Mock
    private WalletRepository walletRepository;

    @Mock
    private WalletEntityMapper walletEntityMapper;

    @InjectMocks
    private CreateWalletAdapter createWalletAdapter;

    @Test
    @DisplayName("Should map Wallet to WalletEntity and save it successfully")
    void shouldMapAndSaveWalletSuccessfully() {
        // Arrange
        Wallet wallet = new Wallet();
        wallet.setId(UUID.randomUUID());

        WalletEntity walletEntity = new WalletEntity();

        when(walletEntityMapper.toWalletEntity(wallet)).thenReturn(walletEntity);

        // Act
        createWalletAdapter.create(wallet);

        // Assert
        verify(walletEntityMapper, times(1)).toWalletEntity(wallet);
        verify(walletRepository, times(1)).save(walletEntity);
    }
}

