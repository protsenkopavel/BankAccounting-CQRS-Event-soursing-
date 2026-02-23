package net.protsenko.banking.bankaccounting.service.event;

import net.protsenko.banking.bankaccounting.events.AbstractEvent;

public interface EventService {

    void create(AbstractEvent event);

}
