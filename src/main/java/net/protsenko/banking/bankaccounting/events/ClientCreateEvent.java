package net.protsenko.banking.bankaccounting.events;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.protsenko.banking.bankaccounting.domain.aggregate.Aggregate;
import net.protsenko.banking.bankaccounting.domain.model.Client;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class ClientCreateEvent extends AbstractEvent {

    public ClientCreateEvent(Client payload) {
        super(null, EventType.CLIENT_CREATE, payload);
    }

    @Override
    public void Apply(Aggregate aggregate) {

    }
}
