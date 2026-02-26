package net.protsenko.banking.bankaccounting.web.controller;

import lombok.RequiredArgsConstructor;
import net.protsenko.banking.bankaccounting.domain.model.Card;
import net.protsenko.banking.bankaccounting.service.card.CardService;
import net.protsenko.banking.bankaccounting.web.dto.CardDTO;
import net.protsenko.banking.bankaccounting.web.dto.TransactionDTO;
import net.protsenko.banking.bankaccounting.web.dto.mapper.CardMapper;
import net.protsenko.banking.bankaccounting.web.dto.mapper.TransactionMapper;
import net.protsenko.banking.bankaccounting.web.security.SecurityUser;
import net.protsenko.banking.bankaccounting.web.security.service.SecurityService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/cards")
@RequiredArgsConstructor
public class CardController {
    private final CardService cardService;
    private final SecurityService securityService;
    private final CardMapper cardMapper;
    private final TransactionMapper transactionMapper;

    @PostMapping
    public void create() {
        SecurityUser user = securityService.getUserFromRequest();
        cardService.createByClientId(user.getId());
    }

    @GetMapping("/{id}")
    @PreAuthorize("@ssi.canAccessCard(#id)")
    public CardDTO getById(@PathVariable UUID id) {
        Card card = cardService.getById(id);
        return cardMapper.toDTO(card);
    }

    @GetMapping("/{id}/transaction")
    @PreAuthorize("@ssi.canAccessCard(#id)")
    public List<TransactionDTO> getTransactions(@PathVariable UUID id) {
        Card card = cardService.getById(id);
        return transactionMapper.toDTO(card.getTransactions());
    }
}
