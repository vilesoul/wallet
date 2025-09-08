package com.management.wallet.adapters.out;

import com.management.wallet.adapters.out.repository.WalletRepository;
import com.management.wallet.adapters.out.repository.mapper.WalletEntityMapper;
import com.management.wallet.application.core.domain.Wallet;
import com.management.wallet.application.ports.out.GetAllWalletOutputPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GetAllWalletAdapter implements GetAllWalletOutputPort {

    private static final Logger log = LoggerFactory.getLogger(GetAllWalletAdapter.class);
   @Autowired
    private WalletRepository walletRepository;

   @Autowired
   private WalletEntityMapper walletEntityMapper;

    @Override
    public List<Wallet> findAll() {
        log.info("Searching all wallets");
        return walletEntityMapper.toWallet(walletRepository.findAll());
    }
}
