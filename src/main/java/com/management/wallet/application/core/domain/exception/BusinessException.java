package com.management.wallet.application.core.domain.exception;

public abstract class BusinessException extends RuntimeException{
    public BusinessException(String message){
        super(message);
    }
}
