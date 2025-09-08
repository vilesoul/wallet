package com.management.wallet.application.core.usecase;

import com.management.wallet.adapters.out.dto.BalanceAt;
import com.management.wallet.application.core.domain.exception.BalanceNotFoundException;
import com.management.wallet.application.ports.in.GetHistoricalBalanceInputPort;
import com.management.wallet.application.ports.out.GetHistoricalBalanceOutputPort;

import java.time.LocalDateTime;
import java.util.UUID;

public class GetHistoricalBalanceUseCase implements GetHistoricalBalanceInputPort {

    private final GetHistoricalBalanceOutputPort getHistoricalBalanceOutputPort;

    public GetHistoricalBalanceUseCase(GetHistoricalBalanceOutputPort getHistoricalBalanceOutputPort) {
        this.getHistoricalBalanceOutputPort = getHistoricalBalanceOutputPort;
    }

    @Override
    public BalanceAt findByWalletIdAndOccuredAt(UUID uuid, LocalDateTime dateTime) {

        BalanceAt balanceAt = getHistoricalBalanceOutputPort.findByWalletIdAndOccuredAt(uuid, dateTime);

        if (balanceAt != null) {
            return balanceAt;
        }else{
            throw new BalanceNotFoundException();
        }

    }
}
