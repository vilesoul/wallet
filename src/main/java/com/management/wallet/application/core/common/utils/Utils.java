package com.management.wallet.application.core.common.utils;

import com.management.wallet.application.core.domain.LedgerEntry;
import com.management.wallet.application.core.domain.Wallet;
import com.management.wallet.application.core.domain.exception.WalletNotFoundException;
import com.management.wallet.application.ports.out.GetWalletOutputPort;
import org.slf4j.MDC;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class Utils {

    public static LedgerEntry toLedgeEntrie(Wallet wallet, String description, LedgerEntry.EntryType type){

        if(wallet != null){
            LedgerEntry ledgerEntry = new LedgerEntry();

            ledgerEntry.setId(UUID.randomUUID());
            ledgerEntry.setWallet(wallet);
            ledgerEntry.setWalletId(wallet.getId());
            ledgerEntry.setAmount(wallet.getBalance());
            ledgerEntry.setDescription(description);
            ledgerEntry.setCorrelationId(String.valueOf(MDC.get("correlationId")));

            if(wallet.getCreatedAt()!= null && wallet.getUpdatedAt() == null){
                ledgerEntry.setOccurredAt(wallet.getCreatedAt());
            }else if(wallet.getCreatedAt()!= null && wallet.getUpdatedAt() != null){
                ledgerEntry.setOccurredAt(wallet.getUpdatedAt());
            }
            ledgerEntry.setType(type);

            return ledgerEntry;

        }else{
            throw new WalletNotFoundException();
        }
    }

    public static Wallet getWallet(UUID uuid, GetWalletOutputPort getWalletOutputPort){
        Wallet wallet = getWalletOutputPort.findById(uuid);
        if(wallet != null){
            return wallet;
        }else{
            throw new WalletNotFoundException();
        }

    }

    public static LocalDateTime parseDate(String dateTimeStr) {
        DateTimeFormatter formatter;

        // Conta quantos dígitos existem após o ponto nos segundos
        int fractionalDigits = 0;
        if (dateTimeStr.contains(".")) {
            fractionalDigits = dateTimeStr.substring(dateTimeStr.indexOf('.') + 1).length();
        }

        // Escolhe o formato correto
        switch (fractionalDigits) {
            case 6:
                formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSSSS");
                break;
            case 5:
                formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSSS");
                break;
            case 3:
                formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS");
                break;
            default:
                throw new IllegalArgumentException("Unsupported date format: " + dateTimeStr);
        }

        return LocalDateTime.parse(dateTimeStr, formatter);
    }
}
