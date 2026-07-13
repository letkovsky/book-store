package com.company.service;

import com.company.entity.Author;

public interface AuthorService {
    boolean save(Author author);

    void updateName(int id, String name);

    void updateDescription(int id, String description);

    void delete(int id);

    void delete(String name);

    Author[] getAll();

    Author getById(int id);

    Author getByName(String name);
}
