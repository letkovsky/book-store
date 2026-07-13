package com.company.storage.inmemory;

import com.company.entity.Role;
import com.company.entity.User;
import com.company.storage.UserStorage;

import java.util.Arrays;

public class InMemoryUserStorage implements UserStorage {

    private static User[] users = new User[10];
    private int count;

    {
        save(new User("Admin", "admin", "adminadmin", Role.ADMIN));
    }

    @Override
    public void save(User user) {
        users[count] = user;
        user.setId(++count);
    }

    @Override
    public void deleteById(int id) {
        for (int i = 0; i < users.length; i++) {
            if (users[i] == null) break;
            if (users[i].getId() == id) {
                for (int j = i; j < users.length - 1; j++) {
                    users[j] = users[j + 1];
                }
                break;
            }
        }
    }

    @Override
    public void deleteByLogin(String login) {
        for (int i = 0; i < users.length; i++) {
            if (users[i] == null) break;
            if (users[i].getLogin().equals(login)) {
                for (int j = i; j < users.length - 1; j++) {
                    users[j] = users[j + 1];
                }
                break;
            }
        }
    }

    @Override
    public void updatePassword(int id, String password) {
        for (int i = 0; i < users.length; i++) {
            if (users[i] == null) break;
            if (users[i].getId() == id) {
                users[i].setPassword(password);
            }
        }
    }

    @Override
    public void updateName(int id, String name) {
        for (int i = 0; i < users.length; i++) {
            if (users[i] == null) break;
            if (users[i].getId() == id) {
                users[i].setName(name);
            }
        }
    }

    @Override
    public void updateLogin(int id, String login) {
        for (int i = 0; i < users.length; i++) {
            if (users[i] == null) break;
            if (users[i].getId() == id) {
                users[i].setLogin(login);
            }
        }
    }

    @Override
    public User[] getAll() {
        int size = 0;
        for (int i = 0; i < users.length; i++) {
            if (users[i] != null) {
                size++;
            }
        }
        return Arrays.copyOf(this.users, size);
    }

    @Override
    public User[] getAllByName(String name) {
        int size = 0;
        for (int i = 0; i < users.length; i++) {
            if (users[i].getName().equals(name)) {
                size++;
            }
        }
        User[] newUsers = new User[size];
        for (int i = 0, j = 0; i < users.length; i++) {
            if (users[i].getName().equals(name)) {
                newUsers[j++] = users[i];
            }

        }
        return newUsers;
    }

    @Override
    public User getById(int id) {
        for (int i = 0; i < users.length; i++) {
            if (users[i] == null) break;
            if (users[i].getId() == id) {
                return users[i];
            }
        }
        return null;
    }

    @Override
    public User getByLogin(String login) {
        for (int i = 0; i < users.length; i++) {
            if (users[i] == null) break;
            if (users[i].getLogin().equals(login)) {
                return users[i];
            }
        }
        return null;
    }

    @Override
    public boolean contains(String login) {
        for (int i = 0; i < users.length; i++) {
            if (users[i] == null) break;
            if (users[i].getLogin().equals(login)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean contains(int id) {
        for (int i = 0; i < users.length; i++) {
            if (users[i] == null) break;
            if (users[i].getId() == id) {
                return true;
            }
        }
        return false;
    }
}
