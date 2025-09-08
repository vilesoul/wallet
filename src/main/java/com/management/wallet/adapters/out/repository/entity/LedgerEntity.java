package com.management.wallet.adapters.out.repository.entity;

import com.management.wallet.application.core.domain.LedgerEntry;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "ledger_entries",
        indexes = {
                @Index(name = "idx_ledger_wallet", columnList = "walletId"),
                @Index(name = "idx_ledger_occurred_at", columnList = "occurredAt"),
                @Index(name = "idx_ledger_wallet_occurred_at", columnList = "walletId, occurredAt")
        })
public class LedgerEntity {
    @Id
    private UUID id;
    @ManyToOne(optional = false) // many releases for 1 wallet
    @JoinColumn(name = "walletId", referencedColumnName = "id")
    private WalletEntity wallet;
    private BigDecimal amount;
    private LocalDateTime occurredAt;
    private String type;
    private String correlationId;

    private String description;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDateTime getOccurredAt() {
        return occurredAt;
    }

    public void setOccurredAt(LocalDateTime occurredAt) {
        this.occurredAt = occurredAt;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getCorrelationId() {
        return correlationId;
    }

    public void setCorrelationId(String correlationId) {
        this.correlationId = correlationId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public WalletEntity getWallet() {
        return wallet;
    }

    public void setWallet(WalletEntity wallet) {
        this.wallet = wallet;
    }

}
