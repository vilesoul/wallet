package com.management.wallet.adapters.out.dto;

import java.math.BigDecimal;
import java.util.UUID;

public class Balance {

    private UUID id;
    private BigDecimal balance;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public BigDecimal getAmount() {
        return balance;
    }

    public void setBalance(BigDecimal amount) {
        this.balance = amount;
    }
}
