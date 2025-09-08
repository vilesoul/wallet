package com.management.wallet.adapters.out;

import com.management.wallet.adapters.out.repository.WalletRepository;
import com.management.wallet.adapters.out.repository.entity.WalletEntity;
import com.management.wallet.adapters.out.repository.mapper.WalletEntityMapper;
import com.management.wallet.application.core.domain.Wallet;
import com.management.wallet.application.ports.out.CreateWalletOutputPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CreateWalletAdapter implements CreateWalletOutputPort {

    private static final Logger log = LoggerFactory.getLogger(CreateWalletAdapter.class);
    @Autowired
    private WalletRepository walletRepository;

    @Autowired
    private WalletEntityMapper walletEntityMapper;

    @Override
    public void create(Wallet wallet) {
        log.info("Creating/update wallet: " + wallet.getId());
        WalletEntity walletEntity = walletEntityMapper.toWalletEntity(wallet);
        walletRepository.save(walletEntity);
        log.info("Wallet created/updated");

    }
}
