package view;

import models.User;
import models.Account;
import models.enums.UserRole;
import models.enums.AccountType;
import service.AccountService;
import service.AuthService;
import service.UserService;

import java.util.Optional;
import java.util.Scanner;

public class ConsoleUI {

    private final AuthService authService;
    private final UserService userService;
    private final AccountService accountService;
    private final Scanner scanner;

    public ConsoleUI(AuthService authService, UserService userService, AccountService accountService) {
        this.authService = authService;
        this.userService = userService;
        this.accountService = accountService;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("\n\n\n--------------- Welcome to Banking App -----------------\n");
        while (true) {
            System.out.println("1. Login");
            System.out.println("2. Exit");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    loginFlow();
                    break;
                case "2":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void loginFlow() {
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        Optional<User> userOpt = authService.login(email, password);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            System.out.println("Login Successful! Welcome " + user.getName());
            if (user.getRole() == UserRole.ADMIN) {
                adminMenu(user);
            } else {
                userMenu(user);
            }
        } else {
            System.out.println("Invalid Credentials.");
        }
    }

    private void adminMenu(User admin) {
        while (true) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Add User");
            System.out.println("2. View User");
            System.out.println("3. View All Users");
            System.out.println("4. Update User");
            System.out.println("5. Remove User");
            System.out.println("6. Create Account for User");
            System.out.println("7. Manage User Accounts");
            System.out.println("8. Logout");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addUserFlow();
                    break;
                case "2":
                    viewUserFlow();
                    break;
                case "3":
                    viewAllUsersFlow();
                    break;
                case "4":
                    updateUserFlow();
                    break;
                case "5":
                    removeUserFlow();
                    break;
                case "6":
                    createAccountForUserFlow();
                    break;
                case "7":
                    manageUserAccountsFlow();
                    break;
                case "8":
                    authService.logout();
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void createAccountForUserFlow() {
        System.out.print("Enter User Email to attach account to: ");
        String email = scanner.nextLine();
        Optional<User> userOpt = userService.getUser(email);

        if (userOpt.isPresent()) {
            User user = userOpt.get();
            System.out.println("User Found: " + user.getName());
            createAccountFlow(user);
        } else {
            System.out.println("User with email " + email + " not found.");
        }
    }

    private void manageUserAccountsFlow() {
        System.out.print("Enter User Email to manage accounts: ");
        String email = scanner.nextLine();
        Optional<User> userOpt = userService.getUser(email);

        if (userOpt.isPresent()) {
            User user = userOpt.get();
            System.out.println("User Found: " + user.getName());

            while(true) {
                System.out.println("\n--- Manage Accounts for (" + user.getEmail() + ") ---");
                viewAccountsFlow(user);
                System.out.println("1. Delete an Account");
                System.out.println("2. Back to Admin Menu");
                System.out.print("Choose option: ");
                String choice = scanner.nextLine();

                if (choice.equals("1")) {
                     System.out.print("Enter Account Number to Delete: ");
                     String accNum = scanner.nextLine();
                     try {
                         accountService.deleteAccount(user, accNum);
                         System.out.println("Account deleted.");
                     } catch (Exception e) {
                         System.out.println("Error deleting account.");
                     }
                } else if (choice.equals("2")) {
                    break;
                } else {
                    System.out.println("Invalid option");
                }
            }
        } else {
            System.out.println("User with email " + email + " not found.");
        }
    }

    private void userMenu(User user) {
        while (true) {
            System.out.println("\n--- User Menu (" + user.getName() + ") ---");
            // Ensure user has at least one account for demo purposes, or let them create one?
            // For simplicity, let's assume operations are on 'primary' account or ask for account ID.
            // Let's list accounts first.

            System.out.println("1. View Accounts & Balance");
            System.out.println("2. Create New Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Logout");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    viewAccountsFlow(user);
                    break;
                case "2":
                    createAccountFlow(user);
                    break;
                case "3":
                    depositFlow(user);
                    break;
                case "4":
                    withdrawFlow(user);
                    break;
                case "5":
                    authService.logout();
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // --- Admin Flows ---

    private void addUserFlow() {
        System.out.println("Enter Name: ");
        String name = scanner.nextLine();
        System.out.println("Enter Email: ");
        String email = scanner.nextLine();
        System.out.println("Enter Password: ");
        String password = scanner.nextLine();
        System.out.println("Enter Phone: ");
        String phone = scanner.nextLine();
        System.out.println("Enter Address: ");
        String address = scanner.nextLine();

        // Default to USER role for created users via this menu
        try {
            userService.createUser(name, password, email, phone, address, UserRole.USER);
            System.out.println("User created successfully.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void viewUserFlow() {
        System.out.print("Enter Email to search: ");
        String email = scanner.nextLine();
        Optional<User> userOpt = userService.getUser(email);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            System.out.println("\n--- User Details ---");
            System.out.println("ID:       " + user.getId());
            System.out.println("Name:     " + user.getName());
            System.out.println("Email:    " + user.getEmail());
            System.out.println("Phone:    " + user.getPhoneNumber());
            System.out.println("Address:  " + user.getAddress());
            System.out.println("Role:     " + user.getRole());
            System.out.println("Accounts: " + user.getAccounts().size());
            // Could list accounts here too if desired, but kept simple for now unless requested.
        } else {
            System.out.println("User not found.");
        }
    }

    private void viewAllUsersFlow() {
        userService.getAllUsers().forEach(u ->
            System.out.println(u.getId() + ": " + u.getName() + " (" + u.getRole() + ") - " + u.getEmail())
        );
    }

    private void updateUserFlow() {
        System.out.print("Enter Email of user to update: ");
        String email = scanner.nextLine();
        Optional<User> userOpt = userService.getUser(email);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            System.out.print("Enter New Name (current: " + user.getName() + "): ");
            String name = scanner.nextLine();
            if (!name.isEmpty()) user.setName(name);

            System.out.print("Enter New Phone (current: " + user.getPhoneNumber() + "): ");
            String phone = scanner.nextLine();
            if (!phone.isEmpty()) user.setPhoneNumber(phone);

            System.out.print("Enter New Address (current: " + user.getAddress() + "): ");
            String address = scanner.nextLine();
            if (!address.isEmpty()) user.setAddress(address);

            userService.updateUser(user);
            System.out.println("User updated.");
        } else {
            System.out.println("User not found.");
        }
    }

    private void removeUserFlow() {
        System.out.print("Enter Email to delete: ");
        String email = scanner.nextLine();
        if (userService.deleteUser(email)) {
            System.out.println("User deleted.");
        } else {
            System.out.println("User not found.");
        }
    }

    // --- User Flows ---

    private void viewAccountsFlow(User user) {
        if (user.getAccounts().isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }
        for (Account acc : user.getAccounts()) {
            System.out.println("Account: " + acc.getAccountNumber() + " | Type: " + acc.getAccountType() + " | Balance: $" + acc.getBalance());
        }
    }

    private void createAccountFlow(User user) {
        System.out.println("Choose Account Type: 1. SAVINGS, 2. CURRENT");
        String typeChoice = scanner.nextLine();
        AccountType type = typeChoice.equals("2") ? AccountType.CURRENT : AccountType.SAVINGS;

        System.out.print("Initial Deposit: ");
        try {
            double initial = Double.parseDouble(scanner.nextLine());
            Account acc = accountService.createAccount(user, type, initial);
            System.out.println("Account created! Number: " + acc.getAccountNumber());
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount.");
        }
    }

    private void depositFlow(User user) {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine();
        System.out.print("Amount to Deposit: ");
        try {
            double amount = Double.parseDouble(scanner.nextLine());
            accountService.deposit(accNum, amount);
            System.out.println("Deposited successfully.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void withdrawFlow(User user) {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine();
        System.out.print("Amount to Withdraw: ");
        try {
            double amount = Double.parseDouble(scanner.nextLine());
            accountService.withdraw(accNum, amount);
            System.out.println("Withdrawn successfully.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
