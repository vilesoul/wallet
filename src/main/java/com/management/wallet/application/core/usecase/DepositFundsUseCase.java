package com.management.wallet.application.core.usecase;

import com.management.wallet.application.core.common.utils.Utils;
import com.management.wallet.application.core.domain.LedgerEntry;
import com.management.wallet.application.core.domain.Wallet;
import com.management.wallet.application.core.domain.exception.ValueLessThanZeroException;
import com.management.wallet.application.core.domain.exception.WalletNotFoundException;
import com.management.wallet.application.ports.in.DepositFundsInputPort;
import com.management.wallet.application.ports.out.CreateLedgeEntrieOutputPort;
import com.management.wallet.application.ports.out.CreateWalletOutputPort;
import com.management.wallet.application.ports.out.GetWalletOutputPort;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class DepositFundsUseCase implements DepositFundsInputPort {

    private final CreateWalletOutputPort createWalletOutputPort;


    private final CreateLedgeEntrieOutputPort createLedgeEntrieOutputPort;

    private final GetWalletOutputPort getWalletOutputPort;

    public DepositFundsUseCase(CreateWalletOutputPort createWalletOutputPort, CreateLedgeEntrieOutputPort createLedgeEntrieOutputPort, GetWalletOutputPort getWalletOutputPort) {
        this.createWalletOutputPort = createWalletOutputPort;
        this.createLedgeEntrieOutputPort = createLedgeEntrieOutputPort;
        this.getWalletOutputPort = getWalletOutputPort;
    }

    @Override
    public void deposit(UUID id, BigDecimal amount) {

        if(amount.doubleValue() <= 0){
           throw new ValueLessThanZeroException();

        }else{
            Wallet wallet = getWallet(id);
            BigDecimal sum =  wallet.getBalance().add(amount);
            wallet.setBalance(sum);
            wallet.setUpdatedAt(LocalDateTime.now());
            createWalletOutputPort.create(wallet);

            LedgerEntry ledgerEntry = Utils.
                    toLedgeEntrie(wallet, "Deposit", LedgerEntry.EntryType.DEPOSIT);

            createLedgeEntrieOutputPort.create(ledgerEntry);
        }
    }

    private Wallet getWallet(UUID uuid){
        Wallet wallet = getWalletOutputPort.findById(uuid);
        if(wallet != null){
            return wallet;
        }else{
            throw new WalletNotFoundException();
        }

    }
}
