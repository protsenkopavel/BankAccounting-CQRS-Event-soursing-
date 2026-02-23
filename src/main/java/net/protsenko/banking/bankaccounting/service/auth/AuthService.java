package net.protsenko.banking.bankaccounting.service.auth;

import net.protsenko.banking.bankaccounting.domain.model.Client;
import net.protsenko.banking.bankaccounting.web.dto.LoginRequestDTO;
import net.protsenko.banking.bankaccounting.web.dto.LoginResponseDTO;

public interface AuthService {
    LoginResponseDTO login(LoginRequestDTO loginRequestDTO);

    void register(Client client);
}
