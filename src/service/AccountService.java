package service;

import models.Account;
import models.User;
import java.math.BigDecimal;
import java.util.Optional;

public interface AccountService {
    Account createAccount(User user, models.enums.AccountType type, double initialBalance);
    void deposit(String accountNumber, double amount);
    void withdraw(String accountNumber, double amount);
    double checkBalance(String accountNumber);
    Optional<Account> getAccount(String accountNumber);
    void deleteAccount(User user, String accountNumber);
}
