package com.management.wallet.application.core.usecase;

import com.management.wallet.application.core.common.utils.Utils;
import com.management.wallet.application.core.domain.LedgerEntry;
import com.management.wallet.application.core.domain.Wallet;
import com.management.wallet.application.core.domain.exception.InsufficientBalanceException;
import com.management.wallet.application.core.domain.exception.ValueLessThanZeroException;
import com.management.wallet.application.core.domain.exception.WalletNotFoundException;
import com.management.wallet.application.ports.in.TransferFundsInputPort;
import com.management.wallet.application.ports.out.CreateLedgeEntrieOutputPort;
import com.management.wallet.application.ports.out.CreateWalletOutputPort;
import com.management.wallet.application.ports.out.GetWalletOutputPort;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class TransferFundsUseCase implements TransferFundsInputPort {

    private final CreateWalletOutputPort createWalletOutputPort;

    private final CreateLedgeEntrieOutputPort createLedgeEntrieOutputPort;

    private final GetWalletOutputPort getWalletOutputPort;

    public TransferFundsUseCase(CreateWalletOutputPort createWalletOutputPort, CreateLedgeEntrieOutputPort createLedgeEntrieOutputPort, GetWalletOutputPort getWalletOutputPort) {
        this.createWalletOutputPort = createWalletOutputPort;
        this.createLedgeEntrieOutputPort = createLedgeEntrieOutputPort;
        this.getWalletOutputPort = getWalletOutputPort;
    }


    @Override
    public void transfer(UUID walletSourceId, UUID walletTargetID, BigDecimal amount) {
        if(amount.doubleValue()<= 0){
            throw new ValueLessThanZeroException();
        }
        Wallet sourceWallet = Utils.getWallet(walletSourceId, getWalletOutputPort);
        Wallet targetWallet =  Utils.getWallet(walletTargetID, getWalletOutputPort);


        if(sourceWallet == null || targetWallet == null){
            throw new WalletNotFoundException();
        }else if(sourceWallet.getBalance().doubleValue() <= 0){
            throw new InsufficientBalanceException();
        }else if(amount.doubleValue() > sourceWallet.getBalance().doubleValue()){
            throw new InsufficientBalanceException();
        }

        BigDecimal updateBalanceSourceWallet = sourceWallet.getBalance().subtract(amount);
        BigDecimal updatedBalanceTargetWallet =  targetWallet.getBalance().add(amount);

        sourceWallet.setBalance(updateBalanceSourceWallet);
        sourceWallet.setUpdatedAt(LocalDateTime.now());

        targetWallet.setBalance(updatedBalanceTargetWallet);
        targetWallet.setUpdatedAt(LocalDateTime.now());

        LedgerEntry ledgerEntrySourceWallet = Utils.
                toLedgeEntrie(sourceWallet, "Transfer", LedgerEntry.EntryType.TRANSFER);

        LedgerEntry ledgerEntryTargetWallet = Utils.
                toLedgeEntrie(targetWallet, "Transfer", LedgerEntry.EntryType.TRANSFER);

        createWalletOutputPort.create(sourceWallet);
        createWalletOutputPort.create(targetWallet);

        createLedgeEntrieOutputPort.create(ledgerEntrySourceWallet);
        createLedgeEntrieOutputPort.create(ledgerEntryTargetWallet);
    }
}
