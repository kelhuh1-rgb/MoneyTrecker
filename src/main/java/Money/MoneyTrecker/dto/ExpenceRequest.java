package Money.MoneyTrecker.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ExpenceRequest(
        @PositiveOrZero
        @NotNull
        @Digits(integer = 5, fraction = 2)
        BigDecimal amount,

        @Size(min=3, max=125, message = "The comment must be from 3 or 125 symbol")
        @NotBlank
        String comment) {
}
