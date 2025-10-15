import java.io.*;
import java.util.*;

public class FileManager {
    private static final String FILE_PATH = "users.txt";

    // Save user data
    public static void saveUser(User user) {
        try (FileWriter fw = new FileWriter(FILE_PATH, true)) {
            fw.write(user.getUsername() + "," + user.getPassword() + "," + user.getBalance() + "\n");
        } catch (IOException e) {
            System.out.println("Error saving user: " + e.getMessage());
        }
    }

    // Load users from file
    public static List<User> loadUsers() {
        List<User> users = new ArrayList<>();
        File file = new File(FILE_PATH);

        if (!file.exists()) return users;

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String[] data = scanner.nextLine().split(",");
                if (data.length == 3) {
                    String username = data[0];
                    String password = data[1];
                    double balance = Double.parseDouble(data[2]);
                    users.add(new User(username, password, balance));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading users: " + e.getMessage());
        }
        return users;
    }
    public void showUserTransactions(String username) {
        String fileName = username + "_transactions.txt";
        java.io.File file = new java.io.File(fileName);

        if (!file.exists()) {
            System.out.println("No transactions found for user: " + username);
            return;
        }

        try (java.util.Scanner scanner = new java.util.Scanner(file)) {
            System.out.println("\nTransaction History for " + username + ":");
            while (scanner.hasNextLine()) {
                System.out.println(scanner.nextLine());
            }
            System.out.println();
        } catch (Exception e) {
            System.out.println("Error reading transaction file: " + e.getMessage());
        }
    }
    public void saveTransaction(Transaction transaction) {
        String fileName = transaction.getUsername() + "_transactions.txt";
        try (java.io.FileWriter writer = new java.io.FileWriter(fileName, true)) {
            writer.write(transaction.toString() + "\n");
        } catch (Exception e) {
            System.out.println("Error saving transaction: " + e.getMessage());
        }
    }
    public void saveAllUsers(List<User> users) {
        try (java.io.FileWriter writer = new java.io.FileWriter("users.txt", false)) {
            for (User u : users) {
                writer.write(u.getUsername() + "," + u.getPassword() + "," + u.getBalance() + "\n");
            }
        } catch (Exception e) {
            System.out.println("Error saving users: " + e.getMessage());
        }
    }


}

