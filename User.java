package services;

import interfaces.IUserService;
import models.User;
import models.AuthToken;

import java.io.*;
import java.util.*;

public class FileUserService implements IUserService {

    private final File file;

    public FileUserService(String filename) {
        this.file = new File(filename);
        // create file if it doesn't exist
        try {
            if (!file.exists()) file.createNewFile();
        } catch (IOException e) {
            throw new RuntimeException("Cannot create user storage file", e);
        }
    }

    // Helper: load all users from file
    private List<User> loadAllUsers() {
        List<User> users = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                // Format: UUID;username;password
                String[] parts = line.split(";");
                if (parts.length == 3) {
                    UUID id = UUID.fromString(parts[0]);
                    String username = parts[1];
                    String password = parts[2]; // plain text now
                    users.add(new User(id, username, password));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return users;
    }

    // Helper: save all users to file
    private void saveAllUsers(List<User> users) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, false))) {
            for (User u : users) {
                bw.write(u.getId() + ";" + u.getUsername() + ";" + u.getHashedPassword());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public User register(String username, String password) {
        List<User> users = loadAllUsers();
        for (User u : users) {
            if (u.getUsername().equals(username)) {
                throw new IllegalArgumentException("Username already exists.");
            }
        }
        User newUser = new User(UUID.randomUUID(), username, password); // no hashing
        users.add(newUser);
        saveAllUsers(users);
        return newUser;
    }

    @Override
    public AuthToken login(String username, String password) {
        List<User> users = loadAllUsers();
        for (User u : users) {
            if (u.getUsername().equals(username) && u.getHashedPassword().equals(password)) {
                return new AuthToken(u.getId());
            }
        }
        throw new IllegalArgumentException("Invalid username or password.");
    }

    @Override
    public void deleteAccount(int userID) {
        // convert int to UUID not possible, so throw
        throw new UnsupportedOperationException("Expected UUID, not int. Use file-based deletion with UUID if needed.");
    }

    @Override
    public User getUser(int userID) {
        throw new UnsupportedOperationException("Expected UUID, not int.");
    }

    // Optional helper using UUID
    public User getUser(UUID id) {
        List<User> users = loadAllUsers();
        for (User u : users) {
            if (u.getId().equals(id)) return u;
        }
        return null;
    }

    // Optional helper for deletion by UUID
    public boolean deleteAccount(UUID id) {
        List<User> users = loadAllUsers();
        boolean removed = users.removeIf(u -> u.getId().equals(id));
        if (removed) saveAllUsers(users);
        return removed;
    }
}
