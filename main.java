/**
 * Simple console-based Login & Registration system.
 * Stores users in "users.txt" with format: username:sha256hex(password)
 *
 * Java version: 8+
 */

import java.io.*;
import java.nio.file.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;
// java.io.* and java.nio.file.* let us read/write the user file.

// MessageDigest is used to compute SHA-256 hash of passwords.
// No matter how long the input is,
// the output is always 256 bits (or 64 hexadecimal characters).

// java.util.* gives Map, HashMap, Scanner, etc.


public class main {

    // File where user data is stored
    private static final String USER_FILE = "users.txt";

    // In-memory map of username -> passwordHash
    private static Map<String, String> users = new HashMap<>();

    // Scanner for console input
    private static Scanner scanner = new Scanner(System.in);

   //     USER_FILE is the filename where credentials are saved.

   // users is an in-memory Map storing username -> passwordHash.

   // scanner reads user input from the console.

    public static void main(String[] args) {
        // 1. Load existing users from file (if file exists)
        loadUsersFromFile();

        // 2. Main loop: show menu until user chooses to exit
        while (true) {
            System.out.println("\n=== Welcome ===");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose an option (1-3): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    register();
                    break;
                case "2":
                    login();
                    break;
                case "3":
                    // Save users before exiting
                    saveUsersToFile();
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option. Please enter 1, 2 or 3.");
            }
        }
    }

    /**
     * Load users from USER_FILE into the users map.
     * Each line has format: username:passwordHash
     */
    private static void loadUsersFromFile() {
        Path path = Paths.get(USER_FILE);
        if (!Files.exists(path)) {
            // No file yet — nothing to load
            return;
        }

    //     Path path = Paths.get(USER_FILE);
    //   → Points to the file name users.txt (stored as a constant).

    //      Files.exists(path)
    //   → Checks whether the file actually exists on disk.

    //     If the file doesn’t exist (like the first time you run the program), it returns immediately.

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                // split on first colon
                int idx = line.indexOf(':');
                if (idx == -1) continue; // malformed, skip
                String username = line.substring(0, idx);
                String hash = line.substring(idx + 1);
                users.put(username, hash);
            }
           
            // BufferedReader opens the file for reading, line by line.

            // reader.readLine() reads one line at a time until it returns null (end of file).

            // line.trim() removes extra spaces.

            // if (line.isEmpty()) continue; skips empty lines.

            // line.indexOf(':') finds the position of the colon.

            // If there’s no colon (idx == -1), it skips that line.

            // Otherwise, it splits the string:

            // username → part before :

            // hash → part after :

            // Then stores them in the users map:
        } catch (IOException e) {
            System.out.println("Error reading users file: " + e.getMessage());
        }
    }

    /**
     * Save users map to USER_FILE.
     * Overwrites existing file.
     */
    private static void saveUsersToFile() {
        Path path = Paths.get(USER_FILE);

        try (BufferedWriter writer = Files.newBufferedWriter(path)) {
            for (Map.Entry<String, String> entry : users.entrySet()) {
                writer.write(entry.getKey() + ":" + entry.getValue());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving users file: " + e.getMessage());
        }
    }

    /**
     * Register a new user: prompts for username and password, checks duplicates,
     * hashes password, stores in map and writes to file.
     */
    private static void register() {
        System.out.println("\n--- Register ---");

        System.out.print("Choose a username: ");
        String username = scanner.nextLine().trim();

        if (username.isEmpty()) {
            System.out.println("Username cannot be empty.");
            return;
        }

        if (users.containsKey(username)) {
            System.out.println("Username already exists. Try a different one.");
            return;
        }

        System.out.print("Choose a password: ");
        String password = scanner.nextLine();

        if (password.length() < 4) {
            System.out.println("Password should be at least 4 characters (for demo).");
            return;
        }

        String passwordHash = hashPassword(password);
        if (passwordHash == null) { 
            System.out.println("Failed to hash password. Registration aborted.");
            return;
        }

        users.put(username, passwordHash);
        // Optionally save immediately so data isn't lost
        saveUsersToFile();

        System.out.println("Registration successful! You can now login.");
    }

    /**
     * Login flow: ask for username and password, verify hash matches.
     */
    private static void login() {
        System.out.println("\n--- Login ---");

        System.out.print("Username: ");
        String username = scanner.nextLine().trim();

        if (!users.containsKey(username)) {
            System.out.println("No such user. Please register first.");
            return;
        }

        System.out.print("Password: ");
        String password = scanner.nextLine();

        String passwordHash = hashPassword(password);
        if (passwordHash == null) {
            System.out.println("Error hashing password. Cannot login.");
            return;
        }

        String storedHash = users.get(username);
        if (passwordHash.equals(storedHash)) {
            System.out.println("Login successful. Welcome, " + username + "!");
            // Here you could show a user menu or protected actions
        } else {
            System.out.println("Incorrect password.");
        }
    }

    /**
     * Hashes a password using SHA-256 and returns hex string.
     * Note: For real applications, use salted hashing (e.g., bcrypt or Argon2).
     */
    private static String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] digest = md.digest(password.getBytes("UTF-8"));
            // convert bytes to hex
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException | UnsupportedEncodingException e) {
            // This shouldn't happen in normal Java environments
            e.printStackTrace();
            return null;
        }
    }
}
