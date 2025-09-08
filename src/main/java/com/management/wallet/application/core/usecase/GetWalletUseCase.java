package com.management.wallet.application.core.usecase;

import com.management.wallet.application.core.domain.Wallet;
import com.management.wallet.application.core.domain.exception.WalletNotFoundException;
import com.management.wallet.application.ports.in.GetWalletInputPort;
import com.management.wallet.application.ports.out.GetWalletOutputPort;

import java.util.UUID;

public class GetWalletUseCase implements GetWalletInputPort {

    private final GetWalletOutputPort getWalletOutputPort;

    public GetWalletUseCase(GetWalletOutputPort getWalletOutputPort) {
        this.getWalletOutputPort = getWalletOutputPort;
    }


    @Override
    public Wallet findById(UUID id) {
        Wallet wallet = getWalletOutputPort.findById(id);
        if(wallet!= null){
            return wallet;
        }else{
            throw new WalletNotFoundException();
        }
    }
}
