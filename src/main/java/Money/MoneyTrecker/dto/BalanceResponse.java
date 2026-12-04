package Money.MoneyTrecker.dto;

import Money.MoneyTrecker.model.Currency;

import java.math.BigDecimal;

public record BalanceResponse(long id, BigDecimal amount, Currency currency) {
}
