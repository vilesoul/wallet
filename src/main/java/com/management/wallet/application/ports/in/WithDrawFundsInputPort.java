package com.management.wallet.application.ports.in;

import java.math.BigDecimal;
import java.util.UUID;

public interface WithDrawFundsInputPort {

    void withdraw(UUID uuid, BigDecimal amount);
}
