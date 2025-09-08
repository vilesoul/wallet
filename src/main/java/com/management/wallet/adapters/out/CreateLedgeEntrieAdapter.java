package com.management.wallet.adapters.out;

import com.management.wallet.adapters.out.repository.LedgerRepository;
import com.management.wallet.adapters.out.repository.entity.LedgerEntity;
import com.management.wallet.adapters.out.repository.mapper.LedgerEntityMapper;
import com.management.wallet.application.core.domain.LedgerEntry;
import com.management.wallet.application.ports.out.CreateLedgeEntrieOutputPort;
import org.springframework.beans.factory.annotation.Autowired;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CreateLedgeEntrieAdapter implements CreateLedgeEntrieOutputPort {

    private static final Logger log = LoggerFactory.getLogger(CreateLedgeEntrieAdapter.class);
    @Autowired
    private LedgerRepository ledgerRepository;

    @Autowired
    private LedgerEntityMapper ledgerEntityMapper;


    @Override
    public void create(LedgerEntry ledgerEntry) {
        log.info("Creating ledger entry: " + ledgerEntry.getId());
        LedgerEntity ledgerEntity = ledgerEntityMapper.toLedgerEntity(ledgerEntry);
        ledgerRepository.save(ledgerEntity);
        log.info("Ledger entry created");

    }
}
