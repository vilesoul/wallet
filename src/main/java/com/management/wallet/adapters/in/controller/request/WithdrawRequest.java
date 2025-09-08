package com.management.wallet.adapters.in.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

@Schema(description = "Request object containing the amount to be withdrawn from a wallet")
public class WithdrawRequest {

    @Schema(
            description = "Amount to withdraw. Must be greater than zero and cannot exceed the available balance.",
            example = "150.00",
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