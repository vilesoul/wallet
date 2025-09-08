package com.management.wallet.adapters.in.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * DTO representing the request payload for transferring funds between wallets.
 * Contains the transfer amount, the source wallet ID, and the target wallet ID.
 */
@Schema(description = "Request payload for transferring funds between wallets")
public class TransferRequest {

    @NotNull
    @DecimalMin(value = "0.01", inclusive = true, message = "The amount should be greater than zero")
    @Schema(
            description = "Amount to be transferred",
            example = "150.75",
            minimum = "0.01",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private BigDecimal amount;

    @NotNull
    @NotBlank(message = "sourceWalletId is required")
    @Schema(
            description = "Unique identifier (UUID) of the source wallet",
            example = "550e8400-e29b-41d4-a716-446655440000",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String sourceWalletId;

    @NotNull
    @NotBlank(message = "targetWalletId is required")
    @Schema(
            description = "Unique identifier (UUID) of the target wallet",
            example = "660e8400-e29b-41d4-a716-446655440111",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String targetWalletId;

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getSourceWalletId() {
        return sourceWalletId;
    }

    public void setSourceWalletId(String sourceWalletId) {
        this.sourceWalletId = sourceWalletId;
    }

    public String getTargetWalletId() {
        return targetWalletId;
    }

    public void setTargetWalletId(String targetWalletId) {
        this.targetWalletId = targetWalletId;
    }
}
