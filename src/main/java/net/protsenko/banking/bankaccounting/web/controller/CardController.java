package net.protsenko.banking.bankaccounting.web.controller;

import lombok.RequiredArgsConstructor;
import net.protsenko.banking.bankaccounting.domain.model.Card;
import net.protsenko.banking.bankaccounting.service.card.CardService;
import net.protsenko.banking.bankaccounting.web.dto.CardDTO;
import net.protsenko.banking.bankaccounting.web.dto.TransactionDTO;
import net.protsenko.banking.bankaccounting.web.dto.mapper.CardMapper;
import net.protsenko.banking.bankaccounting.web.dto.mapper.TransactionMapper;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/cards")
@RequiredArgsConstructor
public class CardController {
    private final CardService cardService;
    private final CardMapper cardMapper;
    private final TransactionMapper transactionMapper;

    @PostMapping
    public void create() {
        UUID uuid = UUID.randomUUID();
        cardService.createByClientId(uuid);
    }

    @GetMapping("/{id}")
    public CardDTO getById(@PathVariable UUID id) {
        Card card = cardService.getById(id);
        return cardMapper.toDTO(card);
    }

    @GetMapping("/{id}/transaction")
    public List<TransactionDTO> getTransactions(@PathVariable UUID id) {
        Card card = cardService.getById(id);
        return transactionMapper.toDTO(card.getTransactions());
    }
}
