package com.management.wallet.application.ports.in;

import com.management.wallet.application.core.domain.Wallet;

import java.util.List;

public interface GetAllWalletInputPort {

    List<Wallet> findAll();
}
