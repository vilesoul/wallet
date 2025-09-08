package com.management.wallet.application.ports.in;

import com.management.wallet.application.core.domain.Wallet;

import java.util.UUID;

public interface GetWalletInputPort {

    Wallet findById(UUID id);
}
