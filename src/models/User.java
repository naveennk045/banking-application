package models;

import models.enums.UserRole;
import java.util.ArrayList;
import java.util.List;

public class User {
    private static long userCount = 0;
    private final long id;
    private String name;
    private String password;
    private final UserRole role;
    private String email;
    private String phoneNumber;
    private String address;
    private final List<Account> accounts;

    public User(String name, String password, UserRole role, String email, String phoneNumber, String address) {
        this.id = ++userCount;
        this.name = name;
        this.password = password;
        this.role = role;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.accounts = new ArrayList<>();
    }

    public long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public UserRole getRole() { return role; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public List<Account> getAccounts() { return new ArrayList<>(accounts); }

    public void addAccount(Account account) {
        this.accounts.add(account);
    }

    public void removeAccount(Account account) {
        this.accounts.remove(account);
    }
}
