package net.protsenko.banking.bankaccounting.repository;

import net.protsenko.banking.bankaccounting.events.AbstractEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EventRepository extends JpaRepository<AbstractEvent, Long> {
}
