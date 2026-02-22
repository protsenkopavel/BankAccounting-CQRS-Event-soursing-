package net.protsenko.banking.bankaccounting.events;

import net.protsenko.banking.bankaccounting.domain.aggregate.Aggregate;

public interface Event {
    void Apply(Aggregate agregate);
}
