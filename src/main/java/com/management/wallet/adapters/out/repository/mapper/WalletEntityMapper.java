package com.management.wallet.adapters.out.repository.mapper;

import com.management.wallet.adapters.out.repository.entity.WalletEntity;
import com.management.wallet.application.core.domain.Wallet;
import org.mapstruct.Mapper;

import java.util.List;
import java.util.Optional;

@Mapper(componentModel = "spring")
public interface WalletEntityMapper {

    WalletEntity toWalletEntity(Wallet wallet);

    List<Wallet> toWallet(List<WalletEntity> wallets);

    Wallet toWalletObj(WalletEntity wallet);
}
