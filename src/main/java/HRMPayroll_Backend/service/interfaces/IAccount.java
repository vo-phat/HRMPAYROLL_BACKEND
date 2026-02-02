package HRMPayroll_Backend.service.interfaces;

import HRMPayroll_Backend.dto.account.request.AccountCreationRequest;
import HRMPayroll_Backend.dto.account.request.AccountUpdateRequest;
import HRMPayroll_Backend.entity.Account;

import java.util.List;

public interface IAccount {
    Account createAccount(AccountCreationRequest accountRequest);

    List<Account> getAccounts();

    Account getAccount(int accountId);

    Account updateAccount(int accountId, AccountUpdateRequest accountUpdateRequest);

    void deleteAccount(int accountId);
}
