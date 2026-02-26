package net.protsenko.banking.bankaccounting.web.controller;

import lombok.RequiredArgsConstructor;
import net.protsenko.banking.bankaccounting.domain.model.Client;
import net.protsenko.banking.bankaccounting.service.client.ClientService;
import net.protsenko.banking.bankaccounting.web.dto.AccountDTO;
import net.protsenko.banking.bankaccounting.web.dto.CardDTO;
import net.protsenko.banking.bankaccounting.web.dto.ClientDTO;
import net.protsenko.banking.bankaccounting.web.dto.mapper.AccountMapper;
import net.protsenko.banking.bankaccounting.web.dto.mapper.CardMapper;
import net.protsenko.banking.bankaccounting.web.dto.mapper.ClientMapper;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/clients")
@RequiredArgsConstructor
public class ClientController {
    private final ClientService clientService;
    private final ClientMapper  clientMapper;
    private final CardMapper cardMapper;
    private final AccountMapper accountMapper;

    @GetMapping("/{id}")
    @PreAuthorize("@ssi.canAccessClient(#id)")
    public ClientDTO getById(@PathVariable UUID id) {
        Client client = clientService.getById(id);
        return clientMapper.toDTO(client);
    }

    @GetMapping("/{id}/cards")
    @PreAuthorize("@ssi.canAccessClient(#id)")
    public List<CardDTO> getCardsById(@PathVariable UUID id) {
        Client client = clientService.getById(id);
        return cardMapper.toDTO(client.getCards());
    }

    @GetMapping("/{id}/accounts")
    @PreAuthorize("@ssi.canAccessClient(#id)")
    public AccountDTO getAccountById(@PathVariable UUID id) {
        Client client = clientService.getById(id);
        return accountMapper.toDTO(client.getAccount());
    }
}
