package com.management.wallet.adapters.out;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

import com.management.wallet.adapters.out.repository.WalletRepository;
import com.management.wallet.adapters.out.repository.entity.WalletEntity;
import com.management.wallet.adapters.out.repository.mapper.WalletEntityMapper;
import com.management.wallet.application.core.domain.Wallet;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class GetAllWalletAdapterTests {

    @Mock
    private WalletRepository walletRepository;

    @Mock
    private WalletEntityMapper walletEntityMapper;

    @InjectMocks
    private GetAllWalletAdapter getAllWalletAdapter;

    @BeforeEach
    @DisplayName("Initialize mocks before each test")
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    @DisplayName("Should return a list of wallets when repository has data")
    void shouldReturnListOfWalletsWhenRepositoryHasData() {
        // Arrange
        WalletEntity entity1 = new WalletEntity();
        WalletEntity entity2 = new WalletEntity();
        List<WalletEntity> entities = Arrays.asList(entity1, entity2);

        Wallet wallet1 = new Wallet();
        Wallet wallet2 = new Wallet();
        List<Wallet> wallets = Arrays.asList(wallet1, wallet2);

        when(walletRepository.findAll()).thenReturn(entities);
        when(walletEntityMapper.toWallet(entities)).thenReturn(wallets);

        // Act
        List<Wallet> result = getAllWalletAdapter.findAll();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertSame(wallet1, result.get(0));
        assertSame(wallet2, result.get(1));

        verify(walletRepository, times(1)).findAll();
        verify(walletEntityMapper, times(1)).toWallet(entities);
    }

    @Test
    @DisplayName("Should return an empty list when repository has no data")
    void shouldReturnEmptyListWhenRepositoryHasNoData() {
        // Arrange
        when(walletRepository.findAll()).thenReturn(List.of());
        when(walletEntityMapper.toWallet(List.of())).thenReturn(List.of());

        // Act
        List<Wallet> result = getAllWalletAdapter.findAll();

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());

        verify(walletRepository, times(1)).findAll();
        verify(walletEntityMapper, times(1)).toWallet(List.of());
    }
}

