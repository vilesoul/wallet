package com.management.wallet.adapters.out;

import com.management.wallet.adapters.out.dto.BalanceAt;
import com.management.wallet.adapters.out.repository.LedgerRepository;
import com.management.wallet.adapters.out.repository.entity.LedgerEntity;
import com.management.wallet.adapters.out.repository.mapper.LedgerEntityMapper;
import com.management.wallet.application.ports.out.GetHistoricalBalanceOutputPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class GetHistoricalBalanceAtAdapter implements GetHistoricalBalanceOutputPort {

    private static final Logger log = LoggerFactory.getLogger(GetHistoricalBalanceAtAdapter.class);
    @Autowired
    private LedgerRepository ledgerRepository;

    @Autowired
    private LedgerEntityMapper ledgerEntityMapper;

    @Override
    public BalanceAt findByWalletIdAndOccuredAt(UUID uuid, LocalDateTime dateTime) {
        log.info("Searching by wallet id: " + uuid + " and Occured At: " + dateTime);

       LedgerEntity ledgerEntity = ledgerRepository.findByWalletIdAndOccurredAt(uuid, dateTime);

       log.info("Wallet Id returned: " + ledgerEntity.getWallet().getId());
       log.info("Wallet balance returned: " + ledgerEntity.getAmount());

        return ledgerEntityMapper.toBalanceAt(ledgerEntity);
    }
}
