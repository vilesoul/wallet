package com.management.wallet.application.core.domain.exception;

public class ValueLessThanZeroException extends BusinessException{
    public ValueLessThanZeroException(){
        super("The value cannot be less than or equal to zero.");
    }
}
