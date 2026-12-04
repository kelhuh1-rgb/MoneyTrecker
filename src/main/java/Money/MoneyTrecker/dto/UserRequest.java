package Money.MoneyTrecker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserRequest(
        @NotBlank
        @Size(min=3, max=125)
        String userName,

        @NotBlank
        @Size(min=8, max=125)
        String password) {

}
