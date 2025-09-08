package com.management.wallet.adapters.out.repository;

import com.management.wallet.adapters.out.repository.entity.LedgerEntity;
import com.management.wallet.application.core.domain.LedgerEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.UUID;

public interface LedgerRepository extends JpaRepository<LedgerEntity, UUID> {

    LedgerEntity findByWalletIdAndOccurredAt(UUID walletId, LocalDateTime occurredAt);
}
