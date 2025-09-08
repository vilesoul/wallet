package com.management.wallet.application.core.usecase;

import com.management.wallet.application.core.common.utils.Utils;
import com.management.wallet.application.core.domain.LedgerEntry;
import com.management.wallet.application.core.domain.Wallet;
import com.management.wallet.application.core.domain.exception.InsufficientBalanceException;
import com.management.wallet.application.core.domain.exception.ValueLessThanZeroException;
import com.management.wallet.application.ports.in.WithDrawFundsInputPort;
import com.management.wallet.application.ports.out.CreateLedgeEntrieOutputPort;
import com.management.wallet.application.ports.out.CreateWalletOutputPort;
import com.management.wallet.application.ports.out.GetWalletOutputPort;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class WithdrawFundsUseCase implements WithDrawFundsInputPort {

    private final CreateWalletOutputPort createWalletOutputPort;

    private final CreateLedgeEntrieOutputPort createLedgeEntrieOutputPort;

    private final GetWalletOutputPort getWalletOutputPort;

    public WithdrawFundsUseCase(CreateWalletOutputPort createWalletOutputPort, CreateLedgeEntrieOutputPort createLedgeEntrieOutputPort, GetWalletOutputPort getWalletOutputPort) {
        this.createWalletOutputPort = createWalletOutputPort;
        this.createLedgeEntrieOutputPort = createLedgeEntrieOutputPort;
        this.getWalletOutputPort = getWalletOutputPort;
    }

    @Override
    public void withdraw(UUID uuid, BigDecimal amount) {

        if(amount.doubleValue() <= 0){
            throw new ValueLessThanZeroException();
        }else{
            Wallet wallet = Utils.getWallet(uuid, getWalletOutputPort);
            if(wallet.getBalance().doubleValue() <= 0){
                throw new InsufficientBalanceException();
            }else if(amount.doubleValue() > wallet.getBalance().doubleValue()){
                throw new InsufficientBalanceException();
            }

            BigDecimal updatedBalance = wallet.getBalance().subtract(amount);
            wallet.setBalance(updatedBalance);
            wallet.setUpdatedAt(LocalDateTime.now());
            createWalletOutputPort.create(wallet);

            LedgerEntry ledgerEntry = Utils.
                    toLedgeEntrie(wallet, "Withdraw", LedgerEntry.EntryType.WITHDRAW);

            createLedgeEntrieOutputPort.create(ledgerEntry);
        }

    }
}
