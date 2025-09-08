package com.management.wallet.application.ports.out;

import com.management.wallet.adapters.out.dto.BalanceAt;

import java.time.LocalDateTime;
import java.util.UUID;

public interface GetHistoricalBalanceOutputPort {

    BalanceAt findByWalletIdAndOccuredAt(UUID uuid, LocalDateTime dateTime);


}
