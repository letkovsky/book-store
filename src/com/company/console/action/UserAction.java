package com.company.console.action;

import com.company.entity.User;

public interface UserAction {
    void save();

    void registration();

    void authorization();

    void logout();

    void deleteById();

    void deleteByLogin();

    void updatePassword();

    void updatePasswordByUser();

    void updateName();

    void updateNameByUser();

    void updateLogin();

    void getAll();

    void getAllByName();

    void getById();

    void getByLogin();
}

