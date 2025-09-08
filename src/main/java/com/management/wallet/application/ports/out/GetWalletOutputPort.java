package com.management.wallet.application.ports.out;

import com.management.wallet.application.core.domain.Wallet;

import java.util.UUID;

public interface GetWalletOutputPort {

    Wallet findById(UUID uuid);
}
