package Money.MoneyTrecker.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record RevenueRequest(
        @NotNull
        @Digits(integer = 5, fraction = 2)
        @PositiveOrZero
        BigDecimal amount,

        @NotBlank
        @Size(min=3, max=125, message = "comment must be from 3 to 125 symbol")
        String comment) {
}
