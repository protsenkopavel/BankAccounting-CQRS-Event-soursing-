package net.protsenko.banking.bankaccounting.service.card.impl;

import lombok.RequiredArgsConstructor;
import net.protsenko.banking.bankaccounting.domain.model.Card;
import net.protsenko.banking.bankaccounting.domain.model.Client;
import net.protsenko.banking.bankaccounting.service.card.CardCommandService;
import net.protsenko.banking.bankaccounting.service.card.CardQueryService;
import net.protsenko.banking.bankaccounting.service.card.CardService;
import net.protsenko.banking.bankaccounting.service.client.ClientService;
import org.springframework.stereotype.Service;

import java.util.UUID;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
@RequiredArgsConstructor
public class CardServiceImpl implements CardService {
    private final CardQueryService cardQueryService;
    private final CardCommandService cardCommandService;
    private final ClientService clientService;

    @Override
    public void create(Card command) {
        cardCommandService.create(command);
    }

    @Override
    public Card getById(UUID id) {
        return cardQueryService.getById(id);
    }

    @Override
    public void createByClientId(UUID id) {
        Client client = clientService.getById(id);
        Card card = new Card(client.getAccount());
        cardCommandService.create(card);
    }

    @Override
    public boolean exitsByNumberAndDate(String number, String date) {
        return cardQueryService.existsByNumberAndDate(number, date);
    }

    @Override
    public Card getByNumberAndDateAndCvv(String number, String date, String cvv) {
        return cardQueryService.getByNumberAndDateAndCvv(number, date, cvv);
    }
}
