package com.management.wallet.application.core.domain.exception;

public class WalletNotFoundException extends BusinessException{
    public WalletNotFoundException(){
        super("Wallet not found.");
    }
}
