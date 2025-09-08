package com.management.wallet.application.core.domain.exception;

public class BalanceNotFoundException extends BusinessException{
    public BalanceNotFoundException(){
        super("Balance not found.");
    }
}
