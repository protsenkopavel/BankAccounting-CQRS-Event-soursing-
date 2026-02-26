package net.protsenko.banking.bankaccounting.service.card;

import net.protsenko.banking.bankaccounting.domain.model.Card;
import net.protsenko.banking.bankaccounting.service.QueryService;

public interface CardQueryService extends QueryService<Card> {
    boolean existsByNumberAndDate(String number, String date);

    Card getByNumberAndDateAndCvv(String number, String date, String cvv);
}
