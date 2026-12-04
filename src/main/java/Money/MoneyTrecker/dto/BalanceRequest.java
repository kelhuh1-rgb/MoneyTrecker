package Money.MoneyTrecker.dto;

import Money.MoneyTrecker.model.Currency;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;


public record BalanceRequest(
        @PositiveOrZero
        @NotNull
        @Digits(integer = 5, fraction = 2)
        BigDecimal amount,

        @NotNull
        Currency currency) {
}
