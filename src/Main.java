import models.User;
import models.enums.UserRole;
import repository.DataBase;
import service.AccountService;
import service.AccountServiceImpl;
import service.AuthService;
import service.AuthServiceImpl;
import service.BasicUserService;
import service.UserService;
import view.ConsoleUI;

public class Main {
    public static void main(String[] args) {
        // 1. Initialize Database (DataStore) - Singleton
        DataBase db = DataBase.getInstance();
        // 2. Initialize Services
        UserService userService = new BasicUserService();
        AccountService accountService = new AccountServiceImpl();
        AuthService authService = new AuthServiceImpl();

        // 3. Seed Admin Data
        try {
            userService.createUser("Yogesh", "123456789", "yogesh@gmail.com", "7604947411", "Cuddalur", UserRole.ADMIN);
        } catch (IllegalArgumentException e) {
            System.out.println("Failed to seed admin: " + e.getMessage());
        }

        // 4. Initialize UI
        ConsoleUI consoleUI = new ConsoleUI(authService, userService, accountService);

        // 5. Start
        consoleUI.start();
    }
}
