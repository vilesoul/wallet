package com.management.wallet.application.ports.out;

import com.management.wallet.application.core.domain.LedgerEntry;
import com.management.wallet.application.core.domain.Wallet;

public interface CreateLedgeEntrieOutputPort {

    void create(LedgerEntry ledgerEntry);
}
