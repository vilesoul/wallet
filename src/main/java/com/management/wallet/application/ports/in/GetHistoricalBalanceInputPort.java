package com.management.wallet.application.ports.in;

import com.management.wallet.adapters.out.dto.BalanceAt;

import java.time.LocalDateTime;
import java.util.UUID;

public interface GetHistoricalBalanceInputPort {

    BalanceAt findByWalletIdAndOccuredAt(UUID uuid, LocalDateTime dateTime);
}
