package org.example;
import java.io.*;
import java.util.*;

public class UserManager {

    private static final String FILE = "users.txt";
    public static List<String[]> loadUsers() {
        List<String[]> users = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 3) {
                    users.add(parts);
                }
            }
        } catch (IOException e) {
            // File doesn't exist yet — return empty list
        }
        return users;
    }
    public static boolean login(String username, String password) {
        for (String[] user : loadUsers()) {
            if (user[0].equals(username) && user[1].equals(password)) {
                return true;
            }
        }
        return false;
    }
    public static boolean usernameExists(String username) {
        for (String[] user : loadUsers()) {
            if (user[0].equals(username)) return true;
        }
        return false;
    }

    // Returns true if email is already registered
    public static boolean emailExists(String email) {
        for (String[] user : loadUsers()) {
            if (user[2].equals(email)) return true;
        }
        return false;
    }

    public static void saveUser(String username, String password, String email) {
        try (FileWriter writer = new FileWriter(FILE, true)) {
            writer.write(username + "|" + password + "|" + email + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
