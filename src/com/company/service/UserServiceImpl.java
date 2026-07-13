package com.company.service;

import com.company.entity.User;
import com.company.storage.db.DbUserStorage;
import com.company.storage.inmemory.InMemoryUserStorage;
import com.company.storage.UserStorage;

public class UserServiceImpl implements UserService {

    private UserStorage userStorage = new DbUserStorage();

    @Override
    public boolean save(User user) {
        if (userStorage.contains(user.getLogin())) {
            return false;
        }
        userStorage.save(user);
        return true;
    }

    @Override
    public void deleteById(int id) {
        if (userStorage.contains(id)) {
            userStorage.deleteById(id);
        }
    }

    @Override
    public void deleteByLogin(String login) {
        if (userStorage.contains(login)) {
            userStorage.deleteByLogin(login);
        }
    }

    @Override
    public void updatePassword(int id, String password) {
        if (userStorage.contains(id)) {
            userStorage.updatePassword(id, password);
        }
    }

    @Override
    public void updateName(int id, String name) {
        if (userStorage.contains(name)) {
            userStorage.updateName(id, name);
        }
    }

    @Override
    public void updateLogin(int id, String login) {
        if (userStorage.contains(id) && !userStorage.contains(login)) {
            userStorage.updateLogin(id, login);
        }
    }

    @Override
    public User[] getAll() {
        return userStorage.getAll();
    }

    @Override
    public User[] getAllByName(String name) {
        return userStorage.getAllByName(name);
    }

    @Override
    public User getById(int id) {
        return userStorage.getById(id);
    }

    @Override
    public User getByLogin(String login) {
        if (userStorage.contains(login)) {
            return userStorage.getByLogin(login);
        }
        return null;
    }
}
