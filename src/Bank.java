import java.util.*;

public class Bank {
    private final List<User> users;
    private Scanner scanner = new Scanner(System.in);
    private final FileManager fileManager = new FileManager();
    private User loggedInUser = null;

    public Bank() {
        users = FileManager.loadUsers();
    }

    public void start() {
        while (true) {
            System.out.println("\n--- Secure Bank Menu ---");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> registerUser();
                case 2 -> loginUser();
                case 3 -> {
                    System.out.println("Thank you for using Secure Bank!");
                    return;
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }

    private void registerUser() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        String hashedPassword = Security.hashPassword(password);
        User user = new User(username, hashedPassword, 0.0);

        users.add(user);
        FileManager.saveUser(user);

        System.out.println("✅ Registration successful!");
    }

    private void loginUser() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        for (User u : users) {
            String hashedPassword = Security.hashPassword(password);
            if (u.getUsername().equals(username) && u.getPassword().equals(hashedPassword)) {

                loggedInUser = u;
                System.out.println("✅ Login successful!");
                userMenu();
                return;
            }
        }
        System.out.println("❌ Invalid credentials!");
    }

    private void userMenu() {
        while (true) {
            System.out.println("\n--- Account Menu ---");
            System.out.println("1. View Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View Transactions");
            System.out.println("5. Logout");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> System.out.println("Your balance: $" + loggedInUser.getBalance());
                case 2 -> deposit();
                case 3 -> withdraw();
                case 4 -> fileManager.showUserTransactions(loggedInUser.getUsername());
                case 5 -> {
                    loggedInUser = null;
                    System.out.println("Logged out successfully!");
                    return;
                }
                default -> System.out.println("Invalid option!");
            }

        }
    }

    private void deposit() {
        System.out.print("Enter deposit amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        loggedInUser.deposit(amount);
        fileManager.saveAllUsers(users);
        fileManager.saveTransaction(new Transaction(loggedInUser.getUsername(), "Deposit", amount));
        System.out.println("✅ Deposit successful!");
        fileManager.saveTransaction(new Transaction(loggedInUser.getUsername(), "Deposit", amount));

    }

    private void withdraw() {
        System.out.print("Enter withdraw amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        if (loggedInUser.withdraw(amount)) {
            fileManager.saveAllUsers(users);
            fileManager.saveTransaction(new Transaction(loggedInUser.getUsername(), "Withdraw", amount));
            System.out.println("✅ Withdrawal successful!");
        } else {
            System.out.println("❌ Insufficient funds!");
        }
    }


}
