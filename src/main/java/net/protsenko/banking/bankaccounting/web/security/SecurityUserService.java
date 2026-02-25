package net.protsenko.banking.bankaccounting.web.security;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import net.protsenko.banking.bankaccounting.domain.model.Client;
import net.protsenko.banking.bankaccounting.service.client.ClientService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SecurityUserService implements UserDetailsService {
    private final ClientService  clientService;

    @Override
    @SneakyThrows
    public UserDetails loadUserByUsername(String username) {
        Client client = clientService.getClientByUsername(username);
        return new SecurityUser(client);
    }
}
