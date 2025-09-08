package com.management.wallet.adapters.in.controller.mapper;

import com.management.wallet.adapters.in.controller.request.WalletRequest;
import com.management.wallet.application.core.domain.Wallet;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface WalletMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "active", ignore = true)
    Wallet toWallet(WalletRequest walletRequest);
}
