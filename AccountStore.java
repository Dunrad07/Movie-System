import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

/**
 * Our tiny "database": saves accounts in a plain text file called accounts.txt.
 * Each line of the file is one account written as:  username,password
 *
 * Because the file stays on the computer, the accounts are still there
 * the next time the program runs.
 */
public class AccountStore {

    // The file is created automatically in the folder the program runs from
    private static final String FILE_NAME = "accounts.txt";

    /** Reads every line of the file and returns the usernames and passwords found. */
    private static List<String[]> loadAccounts() {
        List<String[]> accounts = new ArrayList<>();
        Path file = Paths.get(FILE_NAME);
        if (!Files.exists(file)) {
            return accounts; // no file yet = no accounts yet
        }
        try {
            for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
                line = line.replace("﻿", ""); // removes a hidden mark some editors add
                int comma = line.indexOf(',');     // the FIRST comma splits username and password
                if (comma <= 0) continue;          // skip empty or broken lines
                String username = line.substring(0, comma).trim();
                String password = line.substring(comma + 1);
                accounts.add(new String[]{username, password});
            }
        } catch (IOException e) {
            System.out.println("Could not read " + FILE_NAME + ": " + e.getMessage());
        }
        return accounts;
    }

    /** True if this username is already taken (capital letters don't matter: "Ana" = "ana"). */
    public static boolean usernameExists(String username) {
        // The built-in demo account of the login form counts as taken too
        if (username.equalsIgnoreCase(KirkiesLoginForm.DEMO_USERNAME)
                || username.equalsIgnoreCase(KirkiesLoginForm.DEMO_EMAIL)) {
            return true;
        }
        for (String[] account : loadAccounts()) {
            if (account[0].equalsIgnoreCase(username)) {
                return true;
            }
        }
        return false;
    }

    /** Adds a new account as a new line at the end of accounts.txt (creates the file if needed). */
    public static void addAccount(String username, String password) throws IOException {
        String line = username + "," + password + System.lineSeparator();
        Files.write(Paths.get(FILE_NAME), line.getBytes(StandardCharsets.UTF_8),
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    /** True if a saved account has this username (any capitals) and exactly this password. */
    public static boolean checkLogin(String username, String password) {
        for (String[] account : loadAccounts()) {
            if (account[0].equalsIgnoreCase(username) && account[1].equals(password)) {
                return true;
            }
        }
        return false;
    }

/** Updates the password of an existing account using its username. */
public static boolean updatePassword(String username, String newPassword) throws IOException {
    Path file = Paths.get(FILE_NAME);

    if (!Files.exists(file)) {
        return false;
    }

    List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
    boolean found = false;

    for (int i = 0; i < lines.size(); i++) {
        String line = lines.get(i).replace("﻿", "");
        int comma = line.indexOf(',');

        if (comma <= 0) {
            continue;
        }

        String savedUsername = line.substring(0, comma).trim();

        if (savedUsername.equalsIgnoreCase(username)) {
            lines.set(i, savedUsername + "," + newPassword);
            found = true;
            break;
        }
    }

    if (found) {
        Files.write(file, lines, StandardCharsets.UTF_8,
                StandardOpenOption.TRUNCATE_EXISTING);
    }

    return found;
}
}
