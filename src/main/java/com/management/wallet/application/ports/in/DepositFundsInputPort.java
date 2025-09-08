package com.management.wallet.application.ports.in;

import java.math.BigDecimal;
import java.util.UUID;

public interface DepositFundsInputPort {

    void deposit(UUID id, BigDecimal amount);
}
