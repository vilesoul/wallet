package com.management.wallet.application.ports.in;

import java.math.BigDecimal;
import java.util.UUID;

public interface TransferFundsInputPort {

    void transfer(UUID walletSourceId, UUID walletTargetID, BigDecimal amount);
}
