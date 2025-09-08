package com.management.wallet.adapters.in.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

@Schema(description = "Request object containing the amount to be deposited into a wallet")
public class DepositRequest {

    @Schema(
            description = "Amount to deposit. Must be greater than zero.",
            example = "250.00",
            required = true
    )
    @NotNull(message = "amount is required")
    @DecimalMin(value = "0.01", inclusive = true, message = "the amount should be greater than zero")
    private BigDecimal amount;

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
