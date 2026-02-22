package net.protsenko.banking.bankaccounting.events;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.protsenko.banking.bankaccounting.domain.aggregate.Aggregate;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class ClientCreateEvent extends AbstractEvent {

    public ClientCreateEvent(Object payload) {
        super(null, EventType.CLIENT_CREATE, payload);
    }

    @Override
    public void Apply(Aggregate aggregate) {

    }
}
