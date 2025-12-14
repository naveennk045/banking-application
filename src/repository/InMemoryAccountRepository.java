package repository;

import models.Account;
import java.util.Optional;

public class InMemoryAccountRepository implements AccountRepository {
    private final DataBase dataStore;

    public InMemoryAccountRepository() {
        this.dataStore = DataBase.getInstance();
    }

    @Override
    public void save(Account account) {
         if (!findByAccountNumber(account.getAccountNumber()).isPresent()) {
             dataStore.getAccounts().add(account);
         }
    }

    @Override
    public Optional<Account> findByAccountNumber(String accountNumber) {
        return dataStore.getAccounts().stream()
                .filter(a -> a.getAccountNumber().equals(accountNumber))
                .findFirst();
    }

    @Override
    public void update(Account account) {
        // In-memory reference behavior
    }
}
