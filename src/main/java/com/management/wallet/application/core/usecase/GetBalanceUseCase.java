package com.management.wallet.application.core.usecase;

import com.management.wallet.adapters.out.dto.Balance;
import com.management.wallet.application.core.domain.Wallet;
import com.management.wallet.application.core.domain.exception.WalletNotFoundException;
import com.management.wallet.application.ports.in.GetBalanceInputPort;
import com.management.wallet.application.ports.out.GetBalanceOutputPort;
import com.management.wallet.application.ports.out.GetWalletOutputPort;

import java.util.UUID;

public class GetBalanceUseCase implements GetBalanceInputPort {

    private final GetWalletOutputPort getWalletOutputPort;

    public GetBalanceUseCase(GetWalletOutputPort getWalletOutputPort) {
        this.getWalletOutputPort = getWalletOutputPort;
    }


    @Override
    public Balance findBy(UUID id) {
        var wallet = findById(id);
        if(wallet != null){
            Balance balance =  new Balance();
            balance.setId(wallet.getId());
            balance.setBalance(wallet.getBalance());

            return balance;
        }else{
           throw new WalletNotFoundException();
        }
    }

    private Wallet findById(UUID id) {
        return getWalletOutputPort.findById(id);
    }
}
