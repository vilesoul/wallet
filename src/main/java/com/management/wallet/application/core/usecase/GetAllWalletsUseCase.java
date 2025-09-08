package com.management.wallet.application.core.usecase;

import com.management.wallet.application.core.domain.Wallet;
import com.management.wallet.application.core.domain.exception.WalletNotFoundException;
import com.management.wallet.application.ports.in.GetAllWalletInputPort;
import com.management.wallet.application.ports.out.GetAllWalletOutputPort;

import java.util.List;
import java.util.Optional;

public class GetAllWalletsUseCase implements GetAllWalletInputPort {

    private final GetAllWalletOutputPort getAllWalletOutputPort;

    public GetAllWalletsUseCase(GetAllWalletOutputPort getAllWalletOutputPort) {
        this.getAllWalletOutputPort = getAllWalletOutputPort;
    }

    @Override
    public List<Wallet> findAll() {
        return Optional.ofNullable(getAllWalletOutputPort.findAll())
                .filter(list -> !list.isEmpty())
                .orElseThrow(WalletNotFoundException::new);
    }

}
