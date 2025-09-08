package com.management.wallet.application.core.domain.exception;

public class InsufficientBalanceException extends BusinessException{
    public InsufficientBalanceException(){
        super("Insufficient balance to carry out the operation.");
    }
}
