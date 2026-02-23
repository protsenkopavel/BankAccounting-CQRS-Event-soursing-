package net.protsenko.banking.bankaccounting.events;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.protsenko.banking.bankaccounting.domain.aggregate.Aggregate;
import net.protsenko.banking.bankaccounting.domain.model.Account;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class AccountCreateEvent extends AbstractEvent {

    public AccountCreateEvent(Account payload) {
        super(null, EventType.ACCOUNT_CREATE, payload);
    }

    @Override
    public void Apply(Aggregate aggregate) {

    }
}
