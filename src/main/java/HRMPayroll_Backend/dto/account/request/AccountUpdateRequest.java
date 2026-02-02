package HRMPayroll_Backend.dto.account.request;

import HRMPayroll_Backend.entity.Account;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AccountUpdateRequest {
    @Size(min = 8, message = "INVALID_PASSWORD")
    String password;

    @NotNull(message = "INVALID_ROLE")
    Account.Role role;

    @NotNull(message = "INVALID_IS_ACTIVE")
    Boolean isActive;
}
