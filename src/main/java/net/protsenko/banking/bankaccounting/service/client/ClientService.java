package net.protsenko.banking.bankaccounting.service.client;

import net.protsenko.banking.bankaccounting.domain.model.Client;
import net.protsenko.banking.bankaccounting.service.CommandService;
import net.protsenko.banking.bankaccounting.service.QueryService;

public interface ClientService
        extends QueryService<Client>, CommandService<Client> {
    boolean existsByUsername(String username);

    Client getClientByUsername(String username);
}
