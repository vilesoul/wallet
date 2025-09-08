package com.management.wallet.adapters.in.controller.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

@Schema(description = "Request object containing the data required to create a wallet")
public class WalletRequest {

    @Schema(
            description = "Name of the wallet owner",
            example = "John Doe",
            required = true
    )
    @NotBlank(message = "owner is required")
    @NotNull
    private String owner;

    @Schema(
            description = "Initial balance of the wallet. Must be greater than zero.",
            example = "1500.00",
            required = true
    )
    @NotNull(message = "balance is required")
    @DecimalMin(value = "0.01", inclusive = true, message = "the amount should be greater than zero")
    private BigDecimal balance;

    @Schema(
            description = "Currency code in ISO 4217 format (3 characters)",
            example = "USD",
            required = true
    )
    @NotBlank(message = "currencyCode is required")
    @Size(max = 3, min = 3, message = "Must not be longer or shorter than 3 characters")
    @NotNull
    private String currencyCode;

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }
}
