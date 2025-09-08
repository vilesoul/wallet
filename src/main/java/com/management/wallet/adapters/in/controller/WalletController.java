package com.management.wallet.adapters.in.controller;

import com.management.wallet.adapters.in.controller.mapper.WalletMapper;
import com.management.wallet.adapters.in.controller.request.DepositRequest;
import com.management.wallet.adapters.in.controller.request.TransferRequest;
import com.management.wallet.adapters.in.controller.request.WalletRequest;
import com.management.wallet.adapters.in.controller.request.WithdrawRequest;
import com.management.wallet.adapters.out.dto.Balance;
import com.management.wallet.adapters.out.dto.BalanceAt;
import com.management.wallet.application.core.common.utils.Utils;
import com.management.wallet.application.core.domain.Wallet;
import com.management.wallet.application.ports.in.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api/v1/wallets")
public class WalletController {

    @Autowired
    private CreateWalletInputPort createWalletInputPort;

    @Autowired
    private GetAllWalletInputPort getAllWalletInputPort;

    @Autowired
    private GetWalletInputPort getWalletInputPort;

    @Autowired
    private GetBalanceInputPort getBalanceInputPort;

    @Autowired
    private GetHistoricalBalanceInputPort getHistoricalBalanceInputPort;

    @Autowired
    private DepositFundsInputPort depositFundsInputPort;

    @Autowired
    private WithDrawFundsInputPort withDrawFundsInputPort;

    @Autowired
    private TransferFundsInputPort transferFundsInputPort;

    @Autowired
    private WalletMapper walletMapper;

    /**
     * Creates a new wallet.
     *
     * This endpoint receives wallet data in the request body,
     * validates the information, and persists it in the system.
     */
    @Operation(
            summary = "Create wallet",
            description = "Creates a new wallet based on the provided request body data."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Wallet successfully created"),
            @ApiResponse(responseCode = "400", description = "Invalid request data"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @PostMapping
    public ResponseEntity<Void> create(
            @Parameter(
                    description = "Object containing the wallet data to be created",
                    required = true
            )
            @Valid @RequestBody WalletRequest walletRequest
    ) {
        var wallet = walletMapper.toWallet(walletRequest);
        createWalletInputPort.create(wallet);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }


    /**
     * Retrieves all wallets.
     *
     * This endpoint returns a list containing all wallets stored in the system.
     */
    @Operation(
            summary = "Get all wallets",
            description = "Retrieves a list of all wallets available in the system."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202", description = "List of wallets successfully retrieved"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping
    public ResponseEntity<List<Wallet>> findAll() {
        var wallets = getAllWalletInputPort.findAll();
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(wallets);
    }


    /**
     * Retrieves a wallet by its unique identifier.
     *
     * This endpoint searches for a wallet in the system using the provided UUID.
     */
    @Operation(
            summary = "Get wallet by ID",
            description = "Retrieves a wallet from the system based on the provided unique identifier (UUID)."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202", description = "Wallet successfully retrieved"),
            @ApiResponse(responseCode = "400", description = "Invalid UUID format"),
            @ApiResponse(responseCode = "404", description = "Wallet not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Wallet> findById(
            @Parameter(
                    description = "Unique identifier of the wallet in UUID format",
                    example = "123e4567-e89b-12d3-a456-426614174000",
                    required = true
            )
            @PathVariable String id
    ) {
        UUID uuid = UUID.fromString(id);
        var wallet = getWalletInputPort.findById(uuid);
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(wallet);
    }


    /**
     * Retrieves the balance of a specific wallet.
     *
     * This endpoint returns the current balance of the wallet identified by the provided UUID.
     */
    @Operation(
            summary = "Get wallet balance",
            description = "Retrieves the current balance of a wallet based on the provided unique identifier (UUID)."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202", description = "Balance successfully retrieved"),
            @ApiResponse(responseCode = "400", description = "Invalid UUID format"),
            @ApiResponse(responseCode = "404", description = "Wallet not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping("/{id}/balance")
    public ResponseEntity<Balance> findBalance(
            @Parameter(
                    description = "Unique identifier of the wallet in UUID format",
                    example = "123e4567-e89b-12d3-a456-426614174000",
                    required = true
            )
            @PathVariable String id
    ) {
        UUID uuid = UUID.fromString(id);
        var balance = getBalanceInputPort.findBy(uuid);
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(balance);
    }


    /**
     * Retrieves the balance of a specific wallet at a given date and time.
     *
     * This endpoint returns the historical balance of the wallet identified by the provided UUID,
     * at the exact timestamp specified in the request.
     */
    @Operation(
            summary = "Get wallet balance at a specific date and time",
            description = "Retrieves the historical balance of a wallet based on its unique identifier (UUID) and a given timestamp."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202", description = "Historical balance successfully retrieved"),
            @ApiResponse(responseCode = "400", description = "Invalid UUID format or invalid date-time format"),
            @ApiResponse(responseCode = "404", description = "Wallet not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping("/{id}/balance-at")
    public ResponseEntity<BalanceAt> findBalanceAt(
            @Parameter(
                    description = "Unique identifier of the wallet in UUID format",
                    example = "123e4567-e89b-12d3-a456-426614174000",
                    required = true
            )
            @PathVariable String id,

            @Parameter(
                    description = "Date and time to check the balance, in the format 'yyyy-MM-ddTHH:mm:ss.SSSSSS'",
                    example = "2025-09-07T15:30:45.123456",
                    required = true
            )
            @RequestParam("at") String at
    ) {
        UUID uuid = UUID.fromString(id);
        LocalDateTime dateTime = Utils.parseDate(at);
        var balanceAt = getHistoricalBalanceInputPort.findByWalletIdAndOccuredAt(uuid, dateTime);
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(balanceAt);
    }


    @PostMapping("{id}/deposit")
    @Operation(
            summary = "Deposit funds into a wallet",
            description = "Performs a deposit operation for the wallet identified by the given ID. " +
                    "The amount must be greater than zero."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Deposit made successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = String.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request data",
                    content = @Content),
            @ApiResponse(responseCode = "404", description = "Wallet not found",
                    content = @Content)
    })
    public ResponseEntity<String> deposit(
            @Valid @RequestBody
            @Parameter(description = "Deposit request payload containing the amount to deposit", required = true)
            DepositRequest depositRequest,

            @Parameter(description = "UUID of the wallet to receive the deposit", example = "123e4567-e89b-12d3-a456-426614174000", required = true)
            @PathVariable String id) {

        UUID uuid = UUID.fromString(id);
        depositFundsInputPort.deposit(uuid, depositRequest.getAmount());
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body("Deposit made successfully");
    }

    @PostMapping("{id}/withdraw")
    @Operation(
            summary = "Withdraw funds from a wallet",
            description = "Performs a withdrawal operation from the wallet identified by the given ID. " +
                    "The amount must be greater than zero and cannot exceed the available balance."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Withdraw made successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = String.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request data",
                    content = @Content),
            @ApiResponse(responseCode = "404", description = "Wallet not found",
                    content = @Content),
            @ApiResponse(responseCode = "422", description = "Insufficient funds",
                    content = @Content)
    })
    public ResponseEntity<String> withdraw(
            @Valid @RequestBody
            @Parameter(description = "Withdraw request payload containing the amount to withdraw", required = true)
            WithdrawRequest withdrawRequest,

            @Parameter(description = "UUID of the wallet to withdraw from",
                    example = "123e4567-e89b-12d3-a456-426614174000",
                    required = true)
            @PathVariable String id) {

        UUID uuid = UUID.fromString(id);
        withDrawFundsInputPort.withdraw(uuid, withdrawRequest.getAmount());
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body("Withdraw made successfully");
    }

    @PostMapping("/transfer")
    @Operation(
            summary = "Transfer funds between wallets",
            description = "Performs a transfer of funds from a source wallet to a target wallet. " +
                    "Both wallets must exist, and the source wallet must have sufficient balance."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Transfer made successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = String.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request data",
                    content = @Content),
            @ApiResponse(responseCode = "404", description = "Source or target wallet not found",
                    content = @Content),
            @ApiResponse(responseCode = "422", description = "Insufficient funds in source wallet",
                    content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content)
    })
    public ResponseEntity<String> transfer(
            @Valid @RequestBody
            @Parameter(description = "Transfer request payload containing source wallet ID, target wallet ID, and amount to transfer", required = true)
            TransferRequest transferRequest) {

        UUID sourceWalletId = UUID.fromString(transferRequest.getSourceWalletId());
        UUID targetWalletId = UUID.fromString(transferRequest.getTargetWalletId());
        transferFundsInputPort.transfer(sourceWalletId, targetWalletId, transferRequest.getAmount());
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body("Transfer made successfully");
    }

}
