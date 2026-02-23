package net.protsenko.banking.bankaccounting.service.client.impl;

import lombok.RequiredArgsConstructor;
import net.protsenko.banking.bankaccounting.domain.model.Client;
import net.protsenko.banking.bankaccounting.events.ClientCreateEvent;
import net.protsenko.banking.bankaccounting.service.client.ClientCommandService;
import net.protsenko.banking.bankaccounting.service.event.EventService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ClientCommandServiceImpl implements ClientCommandService {
    private final EventService eventService;

    @Override
    public void create(Client command) {
        ClientCreateEvent event = new ClientCreateEvent(command);
        eventService.create(event);
    }
}
