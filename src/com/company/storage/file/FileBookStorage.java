package com.company.storage.file;

import com.company.entity.Author;
import com.company.entity.Book;
import com.company.storage.BookStorage;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


// id title description IDauthor price
public class FileBookStorage implements BookStorage {
    private final String BOOKS_PATH = "books.txt";
    private final String PATTERN = "%d %s %s %d %d \n";


    public static void main(String[] args) {
        FileBookStorage fileBookStorage = new FileBookStorage();
        FileAuthorStorage fileAuthorStorage = new FileAuthorStorage();
        Author byId = fileAuthorStorage.getById(2);
        Book book = new Book("testTitle", "testDescription", byId, 150);
//        fileBookStorage.save(book);
        System.out.println(Arrays.toString(fileBookStorage.getAll()));
        System.out.println(fileBookStorage.getById(2));

    }

    @Override
    public void save(Book book) {
        FileWriter fileWriter = null;
        try {
            fileWriter = new FileWriter(BOOKS_PATH, true);
            String format = String.format(PATTERN, incId(), book.getTitle(), book.getDescription(), book.getAuthor().getId(), book.getPrice());
            fileWriter.write(format);

        } catch (IOException e) {

        } finally {
            try {
                fileWriter.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private int incId() {
        List<Book> all = BookUtil.getAll();
        if (all.size() == 0) return 1;
        return all.get(all.size() - 1).getId() + 1;
    }

    @Override
    public void delete(int id) {
        ArrayList<Book> all = new ArrayList<>(Arrays.asList(getAll()));
        for (Book book : all) {
            if (book.getId() == id) {
                all.remove(book);
                break;
            }
        }
        BookUtil.writeFile(all.toArray(new Book[0]));
    }

    @Override
    public void delete(String title) {
        ArrayList<Book> all = new ArrayList<>(Arrays.asList(getAll())); // удаляет только так
        for (Book book : all) {
            if (book.getTitle().equals(title)) {
                all.remove(book);
                break;
            }
        }
        BookUtil.writeFile(all.toArray(new Book[0]));
    }

    @Override
    public void updateTitle(int id, String newTitle) {
        ArrayList<Book> all = new ArrayList<>(Arrays.asList(getAll()));
        for (Book book : all) {
            if (book.getId() == id) {
                book.setTitle(newTitle);
                break;
            }
        }
        BookUtil.writeFile(all.toArray(new Book[0]));
    }

    @Override
    public void updateDescription(int id, String newDescription) {
        ArrayList<Book> all = new ArrayList<>(Arrays.asList(getAll()));
        for (Book book : all) {
            if (book.getId() == id) {
                book.setDescription(newDescription);
                break;
            }
        }
        BookUtil.writeFile(all.toArray(new Book[0]));
    }

    @Override
    public void updateAuthor(int id, Author newAuthor) {
        ArrayList<Book> all = new ArrayList<>(Arrays.asList(getAll()));
        for (Book book : all) {
            if (book.getId() == id) {
                book.setAuthor(newAuthor);
                break;
            }
        }
        BookUtil.writeFile(all.toArray(new Book[0]));
    }

    @Override
    public void updatePrice(int id, int newPrice) {
        ArrayList<Book> all = new ArrayList<>(Arrays.asList(getAll()));
        for (Book book : all) {
            if (book.getId() == id) {
                book.setPrice(newPrice);
                break;
            }
        }
        BookUtil.writeFile(all.toArray(new Book[0]));
    }

    @Override
    public Book[] getAll() {
        return BookUtil.getAll().toArray(new Book[0]);
    }

    @Override
    public Book getById(int id) {
        Book[] all = getAll();
        for (Book book : all) {
            if (book.getId() == id) return book;
        }
        return null;
    }

    @Override
    public Book getByTitle(String title) {
        Book[] all = getAll();
        for (Book book : all) {
            if (book.getTitle().equals(title)) return book;
        }
        return null;
    }

    @Override
    public Book[] getAllByPrice(int price) {
        Book[] all = getAll();
        ArrayList<Book> newBooks = new ArrayList<>();
        for (Book book : all) {
            if (book.getPrice() == price) {
                newBooks.add(book);
            }
        }
        return newBooks.toArray(new Book[0]);
    }

    @Override
    public Book[] getAllByAuthor(Author author) {
        Book[] all = getAll();
        ArrayList<Book> newBooks = new ArrayList<>();
        for (Book book : all) {
            if (book.getAuthor().equals(author)) {
                newBooks.add(book);
            }
        }
        return newBooks.toArray(new Book[0]);
    }

    @Override
    public boolean contains(String title) {
        Book[] all = getAll();
        for (Book book : all) {
            if (book.getTitle().equals(title)) return true;
        }
        return false;
    }

    @Override
    public boolean contains(int id) {
        Book[] all = getAll();
        for (Book book : all) {
            if (book.getId() == id) return true;
        }
        return false;
    }
}
