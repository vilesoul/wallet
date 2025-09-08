package com.management.wallet.application.ports.out;

import com.management.wallet.adapters.out.dto.Balance;
import com.management.wallet.application.core.domain.Wallet;

import java.util.UUID;

public interface GetBalanceOutputPort {

    Balance findBy(UUID id);
}
