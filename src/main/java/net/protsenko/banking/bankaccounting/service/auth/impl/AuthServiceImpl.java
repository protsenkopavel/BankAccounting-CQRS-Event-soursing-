package net.protsenko.banking.bankaccounting.service.auth.impl;

import io.github.ilyalisov.jwt.config.TokenParameters;
import io.github.ilyalisov.jwt.service.TokenService;
import lombok.RequiredArgsConstructor;
import net.protsenko.banking.bankaccounting.domain.exception.ResourceAlreadyExistsException;
import net.protsenko.banking.bankaccounting.domain.model.Client;
import net.protsenko.banking.bankaccounting.service.auth.AuthService;
import net.protsenko.banking.bankaccounting.service.client.ClientService;
import net.protsenko.banking.bankaccounting.web.dto.LoginRequestDTO;
import net.protsenko.banking.bankaccounting.web.dto.LoginResponseDTO;
import net.protsenko.banking.bankaccounting.web.security.jwt.JWTProperties;
import net.protsenko.banking.bankaccounting.web.security.jwt.TokenType;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final ClientService clientService;
    private final TokenService tokenService;
    private final JWTProperties jwtProperties;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;

    @Override
    public LoginResponseDTO login(LoginRequestDTO request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        LoginResponseDTO response = new LoginResponseDTO();
        response.setAccessToken(
                tokenService.create(
                        TokenParameters.builder(
                                request.getUsername(),
                                TokenType.ACCESS.name(),
                                jwtProperties.getAccess()
                        ).build()
                )
        );

        response.setRefreshToken(
                tokenService.create(
                        TokenParameters.builder(
                                request.getUsername(),
                                TokenType.REFRESH.name(),
                                jwtProperties.getRefresh()
                        ).build()
                )
        );
        return response;
    }

    @Override
    public void register(Client client) {
        if (clientService.existsByUsername(client.getUsername())) {
            throw new ResourceAlreadyExistsException();
        }
        client.setPassword(passwordEncoder.encode(client.getPassword()));
        clientService.create(client);
    }
}
