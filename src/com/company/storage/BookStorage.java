package com.company.storage;

import com.company.entity.Author;
import com.company.entity.Book;

public interface BookStorage {
    void save(Book book);

    void delete(int id);

    void delete(String title);

    void updateTitle(int id, String newTitle);

    void updateDescription(int id, String newDescription);

    void updateAuthor(int id, Author newAuthor);

    void updatePrice(int id, int newPrice);

    Book[] getAll();

    Book getById(int id);

    Book getByTitle(String title);

    Book[] getAllByPrice(int price);

    Book[] getAllByAuthor(Author author);

    boolean contains(String title);

    boolean contains(int id);
}
