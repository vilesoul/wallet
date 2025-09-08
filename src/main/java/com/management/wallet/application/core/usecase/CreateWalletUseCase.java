package com.management.wallet.application.core.usecase;

import com.management.wallet.application.core.common.utils.Utils;
import com.management.wallet.application.core.domain.LedgerEntry;
import com.management.wallet.application.core.domain.Wallet;
import com.management.wallet.application.core.domain.exception.ValueLessThanZeroException;
import com.management.wallet.application.core.domain.exception.WalletNotFoundException;
import com.management.wallet.application.ports.in.CreateWalletInputPort;
import com.management.wallet.application.ports.out.CreateLedgeEntrieOutputPort;
import com.management.wallet.application.ports.out.CreateWalletOutputPort;

import java.time.LocalDateTime;
import java.util.UUID;

public class CreateWalletUseCase implements CreateWalletInputPort {

    private final CreateWalletOutputPort createWalletOutputPort;
    private final CreateLedgeEntrieOutputPort createLedgeEntrieOutputPort;


    public CreateWalletUseCase(CreateWalletOutputPort createWalletOutputPort, CreateLedgeEntrieOutputPort createLedgeEntrieOutputPort) {
        this.createWalletOutputPort = createWalletOutputPort;
        this.createLedgeEntrieOutputPort = createLedgeEntrieOutputPort;
    }

    @Override
    public void create(Wallet wallet){

        if(wallet.getBalance().doubleValue() <=0){
            throw new ValueLessThanZeroException();
        }

        wallet.setId(UUID.randomUUID());
        wallet.setCreatedAt(LocalDateTime.now());
        wallet.setActive(true);
        createWalletOutputPort.create(wallet);

        LedgerEntry ledgerEntry = Utils.toLedgeEntrie(wallet, "New", LedgerEntry.EntryType.NEW);

        if(ledgerEntry != null){
            createLedgeEntrie(ledgerEntry);
        }else{
            throw new WalletNotFoundException();
        }

    }

    private void createLedgeEntrie(LedgerEntry ledgerEntry){
        createLedgeEntrieOutputPort.create(ledgerEntry);
    }

}
