package net.protsenko.banking.bankaccounting.repository;

import net.protsenko.banking.bankaccounting.domain.model.Account;
import net.protsenko.banking.bankaccounting.events.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
}
