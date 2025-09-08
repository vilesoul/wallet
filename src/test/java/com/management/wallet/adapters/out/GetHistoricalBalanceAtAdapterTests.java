package com.management.wallet.adapters.out;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import com.management.wallet.adapters.out.dto.BalanceAt;
import com.management.wallet.adapters.out.repository.LedgerRepository;
import com.management.wallet.adapters.out.repository.entity.LedgerEntity;
import com.management.wallet.adapters.out.repository.entity.WalletEntity;
import com.management.wallet.adapters.out.repository.mapper.LedgerEntityMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class GetHistoricalBalanceAtAdapterTests {

    @Mock
    private LedgerRepository ledgerRepository;

    @Mock
    private LedgerEntityMapper ledgerEntityMapper;

    @InjectMocks
    private GetHistoricalBalanceAtAdapter getHistoricalBalanceAtAdapter;

    private UUID walletId;
    private LocalDateTime occurredAt;

    @BeforeEach
    @DisplayName("Initialize mocks before each test")
    void setUp() {
        MockitoAnnotations.openMocks(this);
        walletId = UUID.randomUUID();
        occurredAt = LocalDateTime.now();
    }

    @Test
    @DisplayName("Should return BalanceAt when ledger entry exists for given wallet ID and date")
    void shouldReturnBalanceAtWhenLedgerEntryExists() {
        // Arrange
        LedgerEntity ledgerEntity = new LedgerEntity();
        WalletEntity walletEntity = new WalletEntity();
        walletEntity.setId(walletId);
        ledgerEntity.setWallet(walletEntity);
        ledgerEntity.setAmount(BigDecimal.valueOf(150.75));

        BalanceAt expectedBalanceAt = new BalanceAt();

        when(ledgerRepository.findByWalletIdAndOccurredAt(walletId, occurredAt))
                .thenReturn(ledgerEntity);
        when(ledgerEntityMapper.toBalanceAt(ledgerEntity))
                .thenReturn(expectedBalanceAt);

        // Act
        BalanceAt result = getHistoricalBalanceAtAdapter.findByWalletIdAndOccuredAt(walletId, occurredAt);

        // Assert
        assertNotNull(result);
        assertSame(expectedBalanceAt, result);

        verify(ledgerRepository, times(1)).findByWalletIdAndOccurredAt(walletId, occurredAt);
        verify(ledgerEntityMapper, times(1)).toBalanceAt(ledgerEntity);
    }

    @Test
    @DisplayName("Should throw NullPointerException when ledger entry is not found")
    void shouldThrowExceptionWhenLedgerEntryNotFound() {
        // Arrange
        when(ledgerRepository.findByWalletIdAndOccurredAt(walletId, occurredAt))
                .thenReturn(null);

        // Act & Assert
        assertThrows(NullPointerException.class, () ->
                getHistoricalBalanceAtAdapter.findByWalletIdAndOccuredAt(walletId, occurredAt)
        );

        verify(ledgerRepository, times(1)).findByWalletIdAndOccurredAt(walletId, occurredAt);
        verifyNoInteractions(ledgerEntityMapper);
    }
}

