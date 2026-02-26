package net.protsenko.banking.bankaccounting.web.controller;

import lombok.RequiredArgsConstructor;
import net.protsenko.banking.bankaccounting.domain.model.Transaction;
import net.protsenko.banking.bankaccounting.service.card.CardService;
import net.protsenko.banking.bankaccounting.service.transaction.TransactionService;
import net.protsenko.banking.bankaccounting.web.dto.OnCreate;
import net.protsenko.banking.bankaccounting.web.dto.TransactionDTO;
import net.protsenko.banking.bankaccounting.web.dto.mapper.TransactionMapper;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {
    private final TransactionService transactionService;
    private final CardService cardService;
    private final TransactionMapper transactionMapper;

    @PostMapping
    @PreAuthorize("@ssi.canAccessCard(#dto.from)")
    public void create(@RequestBody @Validated(OnCreate.class) TransactionDTO dto) {
        if (!cardService.exitsByNumberAndDate(
                dto.getTo().getNumber(),
                dto.getTo().getDate()
        )) {
            throw new IllegalStateException("Card numbers and/or date");
        }
        Transaction transaction = transactionMapper.fromDTO(dto);
        transactionService.create(transaction);
    }

    @GetMapping("/{id}")
    @PreAuthorize("@ssi.canAccessTransaction(#id)")
    public TransactionDTO getById(@PathVariable UUID id) {
        Transaction transaction = transactionService.getById(id);
        return transactionMapper.toDTO(transaction);
    }
}
