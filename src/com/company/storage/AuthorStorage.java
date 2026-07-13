package com.company.storage;

import com.company.entity.Author;

public interface AuthorStorage {
    void save(Author author);

    void updateName(int id, String name);

    void updateDescription(int id, String description);

    void delete(int id);

    void delete(String name);

    Author[] getAll();

    Author getById(int id);

    Author getByName(String name);

    boolean contains(int id);

    boolean contains(String name);

}
