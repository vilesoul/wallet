package com.management.wallet.adapters.out.repository;

import com.management.wallet.adapters.out.repository.entity.WalletEntity;
import com.management.wallet.application.core.domain.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface WalletRepository extends JpaRepository<WalletEntity, UUID> {

}
