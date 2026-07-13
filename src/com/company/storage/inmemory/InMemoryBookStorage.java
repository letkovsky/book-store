package com.company.storage.inmemory;

import com.company.entity.Author;
import com.company.entity.Book;
import com.company.storage.BookStorage;

public class InMemoryBookStorage implements BookStorage {
    private static Book[] books = new Book[10];
    private int count;

    @Override
    public void save(Book book) {
        for (int i = 0; i < books.length; i++) {
            if (books[i] == null) {
                book.setId(++count);
                books[i] = book;
                break;
            }
        }
    }

    @Override
    public void delete(int id) {
        for (int i = 0; i < books.length; i++) {
            if (books[i] == null) break;
            if (books[i].getId() == id) {
                for (int j = i; j < books.length - 1; j++) {
                    books[j] = books[j + 1];
                }
                break;
            }
        }
    }

    @Override
    public void delete(String title) {
        for (int i = 0; i < books.length; i++) {
            if (books[i] == null) break;
            if (books[i].getTitle().equals(title)) {
                for (int j = i; j < books.length - 1; j++) {
                    books[j] = books[j + 1];
                }
                break;
            }
        }
    }

    @Override
    public void updateTitle(int id, String newTitle) {
        for (int i = 0; i < books.length; i++) {
            if (books[i] == null) break;
            if (books[i].getId() == id) {
                books[i].setTitle(newTitle);
            }
        }
    }

    @Override
    public void updateDescription(int id, String newDescription) {
        for (int i = 0; i < books.length; i++) {
            if (books[i] == null) break;
            if (books[i].getId() == id) {
                books[i].setDescription(newDescription);
            }

        }
    }

    @Override
    public void updateAuthor(int id, Author newAuthor) {
        for (int i = 0; i < books.length; i++) {
            if (books[i] == null) break;
            if (books[i].getId() == id) {
                books[i].setAuthor(newAuthor);

            }
        }
    }

    @Override
    public void updatePrice(int id, int newPrice) {
        for (int i = 0; i < books.length; i++) {
            if (books[i] == null) break;
            if (books[i].getId() == id) {
                books[i].setPrice(newPrice);
            }
        }
    }

    @Override
    public Book[] getAll() {
        int sizeOfBooks = 0;
        for (int i = 0; i < books.length; i++) {
            if (books[i] != null) {
                sizeOfBooks++;
            }
        }
        Book[] booksNew = new Book[sizeOfBooks];
        for (int j = 0; j < sizeOfBooks; j++) {
            booksNew[j] = books[j];
        }
        return booksNew;
    }

    @Override
    public Book getById(int id) {
        for (int i = 0; i < books.length; i++) {
            if (books[i] == null) break;
            if (books[i].getId() == id){
                return books[i];
            }
        }
        return null;
    }

    @Override
    public Book getByTitle(String title) {
        for (int i = 0; i < books.length; i++) {
            if (books[i] == null) break;
            if (books[i].getTitle().equals(title)){
                return books[i];
            }
        }
        return null;
    }

    @Override
    public Book[] getAllByPrice(int price) {
        int sizeOfPrice = 0;
        for (int i = 0; i < books.length; i++) {
            if (books[i] == null) break;
            if (books[i].getPrice() == price){
                sizeOfPrice++;
            }
        }
        Book[] newBooks = new Book[sizeOfPrice];
        for (int j = 0, i = 0; j < books.length; j++) {
            if (books[j] == null) break;
            if (books[j].getPrice() == price){
                newBooks[i++] = books[j];
            }
        }
        return newBooks;
    }

    @Override
    public Book[] getAllByAuthor(Author author) {
        int sixeOfAuthors = 0;
        for (int i = 0; i < books.length; i++) {
            if (books[i] == null) break;
            if (books[i].getAuthor().equals(author)){
                sixeOfAuthors++;
            }
        }
        Book[] newBooks = new Book[sixeOfAuthors];
        for (int j = 0, i = 0; j < books.length; j++) {
            if (books[j] == null) break;
            if (books[j].getAuthor().equals(author)){
                newBooks[i++] = books[j];
            }
        }
        return newBooks;
    }

    @Override
    public boolean contains(String title) {
        for (int i = 0; i < books.length; i++) {
            if (books[i] == null) break;
            if (books[i].getTitle().equals(title)){
                return  true;
            }
        }
        return false;
    }

    @Override
    public boolean contains(int id) {
        for (int i = 0; i < books.length; i++) {
            if (books[i] == null) break;
            if (books[i].getId() == id){
                return true;
            }
        }
        return false;
    }
}
