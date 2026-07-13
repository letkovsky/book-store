package com.company.service;

import com.company.entity.User;

public interface UserService {
    boolean save(User user);

    void deleteById(int id);

    void deleteByLogin(String login);

    void updatePassword(int id, String password);

    void updateName(int id, String name);

    void updateLogin(int id, String login);

    User[] getAll();

    User[] getAllByName(String name);

    User getById(int id);

    User getByLogin(String login);
}
