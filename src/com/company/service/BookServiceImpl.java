package com.company.service;

import com.company.entity.Author;
import com.company.entity.Book;
import com.company.storage.BookStorage;
import com.company.storage.db.DbBookStorage;
import com.company.storage.inmemory.InMemoryBookStorage;

public class BookServiceImpl implements BookService {

    private BookStorage bookStorage = new DbBookStorage();


    @Override
    public boolean save(Book book) {
        if (bookStorage.contains(book.getTitle())) {
            return false;
        }
        bookStorage.save(book);
        return true;
    }

    @Override
    public void delete(int id) {
        if (bookStorage.contains(id)) {
            bookStorage.delete(id);
        }
    }

    @Override
    public void delete(String title) {
        if (bookStorage.contains(title)) {
            bookStorage.delete(title);
        }
    }

    @Override
    public void updateTitle(int id, String newTitle) {
        if (bookStorage.contains(id) && !bookStorage.contains(newTitle)) {
            bookStorage.updateTitle(id, newTitle);
        }
    }

    @Override
    public void updateDescription(int id, String newDescription) {
        if (bookStorage.contains(id)) {
            bookStorage.updateDescription(id, newDescription);
        }
    }

    @Override
    public void updateAuthor(int id, Author newAuthor) {
        if (bookStorage.contains(id)) {
            bookStorage.updateAuthor(id, newAuthor);
//            newAuthor.setId(id);// добавил
        }
    }

    @Override
    public void updatePrice(int id, int newPrice) {
        if (bookStorage.contains(id)) {
            bookStorage.updatePrice(id, newPrice);
        }
    }

    @Override
    public Book[] getAll() {
        return bookStorage.getAll();
    }

    @Override
    public Book getById(int id) {
        return bookStorage.getById(id);
    }

    @Override
    public Book getByTitle(String title) {
        return bookStorage.getByTitle(title);
    }

    @Override
    public Book[] getAllByPrice(int price) {
        return bookStorage.getAllByPrice(price);
    }

    @Override
    public Book[] getAllByAuthor(Author author) {
        return bookStorage.getAllByAuthor(author);
    }
}
