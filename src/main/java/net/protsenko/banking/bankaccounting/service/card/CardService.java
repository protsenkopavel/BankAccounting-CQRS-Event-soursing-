package net.protsenko.banking.bankaccounting.service.card;

import net.protsenko.banking.bankaccounting.domain.model.Card;
import net.protsenko.banking.bankaccounting.service.CommandService;
import net.protsenko.banking.bankaccounting.service.QueryService;

import java.util.UUID;

public interface CardService extends QueryService<Card>, CommandService<Card> {
    void createByClientId(UUID id);

    boolean exitsByNumberAndDate(String number, String date);

    Card getByNumberAndDateAndCvv(String number, String date, String cvv);
}
