package repository;

import models.Account;
import models.User;
import java.util.ArrayList;
import java.util.List;

public class DataBase { // Keeping name 'DataBase' to avoid massive rename across project for now, effectively acts as DataStore

    private static DataBase instance = null;

    private final List<Account> accounts;
    private final List<User> users;

    private DataBase() {
        this.accounts = new ArrayList<>();
        this.users = new ArrayList<>();
    }

    public static synchronized DataBase getInstance() {
        if (instance == null) {
            instance = new DataBase();
        }
        return instance;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public List<User> getUsers() {
        return users;
    }
}
