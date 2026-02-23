package net.protsenko.banking.bankaccounting.events;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.protsenko.banking.bankaccounting.domain.aggregate.Aggregate;
import net.protsenko.banking.bankaccounting.domain.model.Transaction;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class TransactionCreateEvent extends AbstractEvent {

    public TransactionCreateEvent(Transaction payload) {
        super(null, EventType.TRANSACTION_CREATE, payload);
    }

    @Override
    public void Apply(Aggregate aggregate) {

    }
}
