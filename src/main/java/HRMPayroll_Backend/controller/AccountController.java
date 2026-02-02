package HRMPayroll_Backend.controller;

import HRMPayroll_Backend.common.response.ApiResponse;
import HRMPayroll_Backend.dto.account.request.AccountCreationRequest;
import HRMPayroll_Backend.dto.account.request.AccountUpdateRequest;
import HRMPayroll_Backend.entity.Account;
import HRMPayroll_Backend.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;

    @PostMapping()
    public ApiResponse<Account> createAccount(@RequestBody @Valid AccountCreationRequest accountCreationRequest) {
        ApiResponse<Account> apiResponse = new ApiResponse<>();

        apiResponse.setResult(accountService.createAccount(accountCreationRequest));

        return apiResponse;
    }

    @GetMapping
    public ApiResponse<List<Account>> getAllAccounts() {
        ApiResponse<List<Account>> apiResponse = new ApiResponse<>();

        apiResponse.setResult(accountService.getAccounts());

        return apiResponse;
    }

    @GetMapping("/{accountId}")
    public ApiResponse<Account> getAccount(@PathVariable int accountId) {
        return ApiResponse.<Account>builder()
                .result(accountService.getAccount(accountId))
                .build();
    }

    @PutMapping("/{accountId}")
    public ApiResponse<Account> updateAccount(@PathVariable int accountId, @RequestBody @Valid AccountUpdateRequest accountUpdateRequest) {
        return ApiResponse.<Account>builder()
                .result(accountService.updateAccount(accountId, accountUpdateRequest))
                .build();
    }

    @DeleteMapping("{accountId}")
    public ApiResponse<Void> deleteAccount(@PathVariable int accountId) {
        accountService.deleteAccount(accountId);
        return ApiResponse.<Void>builder()
                .message("Delete successfully")
                .build();
    }
}
