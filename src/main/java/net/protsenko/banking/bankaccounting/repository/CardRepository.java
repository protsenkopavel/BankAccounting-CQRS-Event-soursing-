package net.protsenko.banking.bankaccounting.repository;

import net.protsenko.banking.bankaccounting.domain.model.Account;
import net.protsenko.banking.bankaccounting.domain.model.Card;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CardRepository extends JpaRepository<Card, UUID> {
}
