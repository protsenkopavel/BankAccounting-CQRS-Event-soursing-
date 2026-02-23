package net.protsenko.banking.bankaccounting.service.card.impl;

import lombok.RequiredArgsConstructor;
import net.protsenko.banking.bankaccounting.domain.model.Card;
import net.protsenko.banking.bankaccounting.service.card.CardCommandService;
import net.protsenko.banking.bankaccounting.service.card.CardQueryService;
import net.protsenko.banking.bankaccounting.service.card.CardService;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CardServiceImpl implements CardService {
    private final CardQueryService cardQueryService;
    private final CardCommandService cardCommandService;

    @Override
    public void create(Card command) {
        cardCommandService.create(command);
    }

    @Override
    public Card getById(UUID id) {
        return cardQueryService.getById(id);
    }
}
