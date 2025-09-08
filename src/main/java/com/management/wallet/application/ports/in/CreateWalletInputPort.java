package com.management.wallet.application.ports.in;

import com.management.wallet.application.core.domain.Wallet;

public interface CreateWalletInputPort {

    void create (Wallet wallet);
}
