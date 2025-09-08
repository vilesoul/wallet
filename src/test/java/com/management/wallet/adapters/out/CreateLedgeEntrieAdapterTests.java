package com.management.wallet.adapters.out;

import static org.mockito.Mockito.*;

import com.management.wallet.adapters.out.repository.LedgerRepository;
import com.management.wallet.adapters.out.repository.entity.LedgerEntity;
import com.management.wallet.adapters.out.repository.mapper.LedgerEntityMapper;
import com.management.wallet.application.core.domain.LedgerEntry;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CreateLedgeEntrieAdapterTests {

    @Mock
    private LedgerRepository ledgerRepository;

    @Mock
    private LedgerEntityMapper ledgerEntityMapper;

    @InjectMocks
    private CreateLedgeEntrieAdapter createLedgeEntrieAdapter;

    @Test
    @DisplayName("Should map LedgerEntry to LedgerEntity and save it successfully")
    void shouldMapAndSaveLedgerEntrySuccessfully() {
        // Arrange
        LedgerEntry ledgerEntry = new LedgerEntry();
        ledgerEntry.setId(java.util.UUID.randomUUID());

        LedgerEntity ledgerEntity = new LedgerEntity();

        when(ledgerEntityMapper.toLedgerEntity(ledgerEntry)).thenReturn(ledgerEntity);

        // Act
        createLedgeEntrieAdapter.create(ledgerEntry);

        // Assert
        verify(ledgerEntityMapper, times(1)).toLedgerEntity(ledgerEntry);
        verify(ledgerRepository, times(1)).save(ledgerEntity);
    }
}

