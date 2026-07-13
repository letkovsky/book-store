package com.company.service;

import com.company.entity.Author;
import com.company.storage.AuthorStorage;
import com.company.storage.db.DbAuthorStorage;
import com.company.storage.inmemory.InMemoryAuthorStorage;

public class AuthorServiceImpl implements AuthorService {

    private AuthorStorage authorStorage = new DbAuthorStorage();


    @Override
    public boolean save(Author author) {
        if (authorStorage.contains(author.getName())){
            return false;
        }
        authorStorage.save(author);
        return true;
    }

    @Override
    public void updateName(int id, String name) {
        if (authorStorage.contains(id) && !authorStorage.contains(name)){
            authorStorage.updateName(id, name);
        }
    }

    @Override
    public void updateDescription(int id, String description) {
        if (authorStorage.contains(id)){
            authorStorage.updateDescription(id, description);
        }
    }

    @Override
    public void delete(int id) {
        if (authorStorage.contains(id)){
            authorStorage.delete(id);
        }
    }

    @Override
    public void delete(String name) {
        if (authorStorage.contains(name)){
            authorStorage.delete(name);
        }
    }

    @Override
    public Author[] getAll() {
        return authorStorage.getAll();
    }

    @Override
    public Author getById(int id) {
        return authorStorage.getById(id);
    }

    @Override
    public Author getByName(String name) {
        return authorStorage.getByName(name);
    }
}
