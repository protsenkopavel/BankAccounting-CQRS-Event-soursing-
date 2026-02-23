package net.protsenko.banking.bankaccounting.web.controller;

import lombok.RequiredArgsConstructor;
import net.protsenko.banking.bankaccounting.domain.model.Client;
import net.protsenko.banking.bankaccounting.service.auth.AuthService;
import net.protsenko.banking.bankaccounting.web.dto.ClientDTO;
import net.protsenko.banking.bankaccounting.web.dto.LoginRequestDTO;
import net.protsenko.banking.bankaccounting.web.dto.LoginResponseDTO;
import net.protsenko.banking.bankaccounting.web.dto.OnCreate;
import net.protsenko.banking.bankaccounting.web.dto.mapper.ClientMapper;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    private final ClientMapper clientMapper;

    @PostMapping("/register")
    public void register(
            @RequestBody @Validated(OnCreate.class) final ClientDTO clientDTO
    ) {
        Client client = clientMapper.fromDTO(clientDTO);
        authService.register(client);
    }

    @PostMapping("/login")
    public LoginResponseDTO login(
            @RequestBody @Validated final LoginRequestDTO loginRequestDTO
    ) {
        return authService.login(loginRequestDTO);
    }
}
