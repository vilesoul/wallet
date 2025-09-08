package com.management.wallet.application.core.usecase;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import com.management.wallet.adapters.out.dto.BalanceAt;
import com.management.wallet.application.core.domain.exception.BalanceNotFoundException;
import com.management.wallet.application.ports.out.GetHistoricalBalanceOutputPort;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class GetHistoricalBalanceUseCaseTests {

    @Mock
    private GetHistoricalBalanceOutputPort getHistoricalBalanceOutputPort;

    @InjectMocks
    private GetHistoricalBalanceUseCase getHistoricalBalanceUseCase;

    @Test
    @DisplayName("Should return historical balance when found")
    void shouldReturnHistoricalBalanceWhenFound() {
        // Arrange
        UUID walletId = UUID.randomUUID();
        LocalDateTime dateTime = LocalDateTime.now();
        BalanceAt balanceAt = new BalanceAt();
        balanceAt.setUuid(walletId);
        balanceAt.setBalance(BigDecimal.valueOf(100.0));

        when(getHistoricalBalanceOutputPort.findByWalletIdAndOccuredAt(walletId, dateTime))
                .thenReturn(balanceAt);

        // Act
        BalanceAt result = getHistoricalBalanceUseCase.findByWalletIdAndOccuredAt(walletId, dateTime);

        // Assert
        assertNotNull(result);
        assertEquals(walletId, result.getUuid());
        assertEquals(BigDecimal.valueOf(100.0), result.getBalance());
        verify(getHistoricalBalanceOutputPort, times(1))
                .findByWalletIdAndOccuredAt(walletId, dateTime);
    }

    @Test
    @DisplayName("Should throw BalanceNotFoundException when historical balance is not found")
    void shouldThrowBalanceNotFoundExceptionWhenNotFound() {
        // Arrange
        UUID walletId = UUID.randomUUID();
        LocalDateTime dateTime = LocalDateTime.now();

        when(getHistoricalBalanceOutputPort.findByWalletIdAndOccuredAt(walletId, dateTime))
                .thenReturn(null);

        // Act & Assert
        assertThrows(BalanceNotFoundException.class,
                () -> getHistoricalBalanceUseCase.findByWalletIdAndOccuredAt(walletId, dateTime));

        verify(getHistoricalBalanceOutputPort, times(1))
                .findByWalletIdAndOccuredAt(walletId, dateTime);
    }
}

