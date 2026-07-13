package com.company.console.action;

import com.company.entity.Author;

public interface AuthorAction {
    void save();

    void updateName();

    void updateDescription();

    void deleteById();

    void deleteByName();

    void getAll();

    void getById();

    void getByName();
}
