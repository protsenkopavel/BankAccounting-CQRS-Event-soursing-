package net.protsenko.banking.bankaccounting.service.auth.impl;

import lombok.RequiredArgsConstructor;
import net.protsenko.banking.bankaccounting.domain.exception.ResourceAlreadyExistsException;
import net.protsenko.banking.bankaccounting.domain.model.Client;
import net.protsenko.banking.bankaccounting.service.auth.AuthService;
import net.protsenko.banking.bankaccounting.service.client.ClientService;
import net.protsenko.banking.bankaccounting.web.dto.LoginRequestDTO;
import net.protsenko.banking.bankaccounting.web.dto.LoginResponseDTO;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final ClientService clientService;

    @Override
    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {
        return null;
    }

    @Override
    public void register(Client client) {
        if (clientService.existsByUsername(client.getUsername())) {
            throw new ResourceAlreadyExistsException();
        }
        client.setPassword(client.getPassword());
        clientService.create(client);
    }
}
