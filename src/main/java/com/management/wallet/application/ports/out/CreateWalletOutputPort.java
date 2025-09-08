package com.management.wallet.application.ports.out;

import com.management.wallet.application.core.domain.Wallet;

public interface CreateWalletOutputPort {

    void create(Wallet wallet);
}
