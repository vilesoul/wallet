package com.management.wallet.adapters.out.repository.mapper;

import com.management.wallet.adapters.out.dto.BalanceAt;
import com.management.wallet.adapters.out.repository.entity.LedgerEntity;
import com.management.wallet.adapters.out.repository.entity.WalletEntity;
import com.management.wallet.application.core.domain.LedgerEntry;
import com.management.wallet.application.core.domain.Wallet;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Mapper(componentModel = "spring")
public interface LedgerEntityMapper {

    LedgerEntity toLedgerEntity(LedgerEntry ledgerEntry);


    @Mapping(target = "uuid", source = "wallet")
    @Mapping(target = "balance", source = "amount")
    @Mapping(target = "dateTime", source = "occurredAt")
    BalanceAt toBalanceAt(LedgerEntity ledgerEntity);

    default UUID map(WalletEntity walletEntity) {
        if (walletEntity == null) {
            return null;
        }
        return walletEntity.getId();
    }


}
