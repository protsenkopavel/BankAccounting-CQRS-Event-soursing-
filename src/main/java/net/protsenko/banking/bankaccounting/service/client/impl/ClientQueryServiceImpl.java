package net.protsenko.banking.bankaccounting.service.client.impl;

import lombok.RequiredArgsConstructor;
import net.protsenko.banking.bankaccounting.domain.exception.ResourceNotFoundException;
import net.protsenko.banking.bankaccounting.domain.model.Client;
import net.protsenko.banking.bankaccounting.repository.ClientRepository;
import net.protsenko.banking.bankaccounting.service.client.ClientQueryService;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ClientQueryServiceImpl implements ClientQueryService {
    private final ClientRepository clientRepository;

    @Override
    public Client getById(UUID id) {
        return clientRepository.findById(id)
                .orElseThrow(ResourceNotFoundException::new);
    }

    @Override
    public Client getClientByUsername(String username) {
        return clientRepository.findByUsername(username)
                .orElseThrow(ResourceNotFoundException::new);
    }

    @Override
    public boolean existsByUsername(String username) {
        return clientRepository.existsByUsername(username);
    }
}
