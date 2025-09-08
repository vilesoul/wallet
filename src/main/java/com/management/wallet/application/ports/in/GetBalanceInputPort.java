package com.management.wallet.application.ports.in;

import com.management.wallet.adapters.out.dto.Balance;

import java.util.UUID;

public interface GetBalanceInputPort {

    Balance findBy(UUID id);

}
