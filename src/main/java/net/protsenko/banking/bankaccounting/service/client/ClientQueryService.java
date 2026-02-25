package net.protsenko.banking.bankaccounting.service.client;

import net.protsenko.banking.bankaccounting.domain.model.Client;
import net.protsenko.banking.bankaccounting.service.QueryService;

public interface ClientQueryService extends QueryService<Client> {
    boolean existsByUsername(String username);

    Client getClientByUsername(String username);
}
