package com.management.wallet.application.ports.out;

import com.management.wallet.application.core.domain.Wallet;

import java.util.List;

public interface GetAllWalletOutputPort {
    List<Wallet> findAll();
}
