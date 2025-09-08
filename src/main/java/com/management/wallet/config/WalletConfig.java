package com.management.wallet.config;

import com.management.wallet.adapters.out.*;
import com.management.wallet.application.core.usecase.*;
import com.management.wallet.application.ports.in.*;
import com.management.wallet.application.ports.out.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class WalletConfig {

    @Bean
    public CreateWalletInputPort createWalletInputPort(){
        return new CreateWalletUseCase(createWalletOutputPort(),createLedgeEntrieOutputPort());
    }

    @Bean
    public CreateWalletOutputPort createWalletOutputPort(){
        return new CreateWalletAdapter();
    }

    @Bean
    public GetAllWalletInputPort getAllWalletInputPort(){
        return new GetAllWalletsUseCase(getAllWalletOutputPort());
    }

    @Bean
    public GetAllWalletOutputPort getAllWalletOutputPort(){
        return new GetAllWalletAdapter();
    }

    @Bean
    public GetWalletInputPort getWalletInputPort(){
        return new GetWalletUseCase(getWalletOutputPort());
    }

    @Bean
    public GetWalletOutputPort getWalletOutputPort(){
        return new GetWalletAdapter();
    }

    @Bean
    public GetBalanceInputPort getBalanceInputPort(){
        return new GetBalanceUseCase(getWalletOutputPort());
    }

    @Bean
    public CreateLedgeEntrieOutputPort createLedgeEntrieOutputPort(){
        return new CreateLedgeEntrieAdapter();
    }

    @Bean
    public GetHistoricalBalanceInputPort getHistoricalBalanceInputPort(){
        return new GetHistoricalBalanceUseCase(getHistoricalBalanceOutputPort());
    }

    @Bean
    public GetHistoricalBalanceOutputPort getHistoricalBalanceOutputPort(){
        return new GetHistoricalBalanceAtAdapter();
    }

    @Bean
    public DepositFundsInputPort depositFundsInputPort(){
        return new DepositFundsUseCase(createWalletOutputPort(), createLedgeEntrieOutputPort(),
                getWalletOutputPort());
    }

    @Bean
    public WithDrawFundsInputPort withDrawFundsInputPort(){
        return new WithdrawFundsUseCase(createWalletOutputPort(), createLedgeEntrieOutputPort(),
                getWalletOutputPort());
    }

    @Bean
    public TransferFundsInputPort transferFundsInputPort(){
        return new TransferFundsUseCase(createWalletOutputPort(), createLedgeEntrieOutputPort(),
                getWalletOutputPort());
    }

}
