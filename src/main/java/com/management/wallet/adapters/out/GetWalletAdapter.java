package com.management.wallet.adapters.out;

import com.management.wallet.adapters.out.repository.WalletRepository;
import com.management.wallet.adapters.out.repository.entity.WalletEntity;
import com.management.wallet.adapters.out.repository.mapper.WalletEntityMapper;
import com.management.wallet.application.core.domain.Wallet;
import com.management.wallet.application.core.domain.exception.WalletNotFoundException;
import com.management.wallet.application.ports.out.GetWalletOutputPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
public class GetWalletAdapter implements GetWalletOutputPort {

    private static final Logger log = LoggerFactory.getLogger(GetWalletAdapter.class);
    @Autowired
    private WalletRepository walletRepository;

    @Autowired
    private WalletEntityMapper walletEntityMapper;

    @Override
    public Wallet findById(UUID id) {
        log.info("Searching by wallet: " + id);

        Optional<WalletEntity> walletOpt = walletRepository.findById(id);
        if(walletOpt.isPresent()){
            log.info("Wallet returned: " + id);
            return  walletEntityMapper.toWalletObj(walletOpt.get());
        }else{
            throw new WalletNotFoundException();
        }
    }
}
