package net.protsenko.banking.bankaccounting.service.client.impl;

import lombok.RequiredArgsConstructor;
import net.protsenko.banking.bankaccounting.domain.model.Client;
import net.protsenko.banking.bankaccounting.service.client.ClientCommandService;
import net.protsenko.banking.bankaccounting.service.client.ClientQueryService;
import net.protsenko.banking.bankaccounting.service.client.ClientService;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {
    private final ClientQueryService clientQueryService;
    private final ClientCommandService clientCommandService;

    @Override
    public void create(Client command) {
        clientCommandService.create(command);
    }

    @Override
    public Client getById(UUID id) {
        return clientQueryService.getById(id);
    }

    @Override
    public Client getClientByUsername(String username) {
        return clientQueryService.getClientByUsername(username);
    }

    @Override
    public boolean existsByUsername(String username) {
        return clientQueryService.existsByUsername(username);
    }
}
