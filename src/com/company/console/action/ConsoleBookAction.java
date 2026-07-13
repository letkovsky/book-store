package com.company.console.action;

import com.company.console.ConsoleApplication;
import com.company.console.vlidator.BookValidator;
import com.company.entity.Author;
import com.company.entity.Book;
import com.company.service.AuthorService;
import com.company.service.AuthorServiceImpl;
import com.company.service.BookService;
import com.company.service.BookServiceImpl;

import static com.company.console.util.ConsoleReader.readInt;
import static com.company.console.util.ConsoleReader.readString;
import static com.company.console.util.ConsoleWriter.writeString;

public class ConsoleBookAction implements BookAction {

    private BookService bookService = new BookServiceImpl();
    private AuthorService authorService = new AuthorServiceImpl();

    @Override
    public void save() {
        writeString("Enter title of book");
        String title = readString();
        if (!BookValidator.validTitle(title)){
            writeString(" Invalid title ");
            return;
        }

        writeString("Enter description of book");
        String description = readString();
        if (!BookValidator.validDescription(description)){
            writeString(" Invalid description ");
            return;
        }

        writeString("Choose author");
        Author[] all = authorService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Author: " + all[i].getName());
        }
        int i = readInt() - 1;
        Author author = all[i];

        writeString("Enter the price of book");
        int price = readInt();
        if (!BookValidator.validPrice(price)){
            writeString(" Invalid price ");
            return;
        }
        bookService.save(new Book(title, description, author, price));
    }

    @Override
    public void deleteById() {
        writeString("Choose book");
        Book[] all = bookService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Title " + all[i].getTitle() + " Description " + all[i].getDescription() + " Author "
                    + all[i].getAuthor() + " Price" + all[i].getPrice());
        }
        int i = readInt() - 1;
        Book book = all[i];
        int id = book.getId();
        bookService.delete(id);
    }

    @Override
    public void deleteByTitle() {
        writeString(" Enter title ");
        String title = readString();
        if (!BookValidator.validTitle(title)){
            writeString(" Invalid title ");
            return;
        }
        bookService.delete(title);
    }

    @Override
    public void updateTitle() {
        writeString(" Choose a book");
        Book[] all = bookService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Title " + all[i].getTitle() + " Description " + all[i].getDescription() + " Author "
                    + all[i].getAuthor() + " Price" + all[i].getPrice());
        }
        int i = readInt() - 1;
        Book book = all[i];
        int id = book.getId();
        writeString(" Enter new title");
        String title = readString();
        if (!BookValidator.validTitle(title)){
            writeString(" Invalid title ");
            return;
        }
        bookService.updateTitle(id, title);
    }

    @Override
    public void updateDescription() {
        writeString(" Choose a book");
        Book[] all = bookService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Title " + all[i].getTitle() + " Description " + all[i].getDescription() + " Author "
                    + all[i].getAuthor() + " Price" + all[i].getPrice());
        }
        int i = readInt() - 1;
        Book book = all[i];
        int id = book.getId();
        writeString(" Enter new description");
        String description = readString();
        if (!BookValidator.validTitle(description)) {
            writeString(" Invalid description ");
            return;
        }
        bookService.updateDescription(id, description);
    }

    @Override
    public void updateAuthor() {
        writeString(" Choose a book ");
        Book[] all = bookService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Title " + all[i].getTitle() + " Description " + all[i].getDescription() + " Author "
                    + all[i].getAuthor() + " Price" + all[i].getPrice());
        }
        int i2 = readInt() - 1;
        Book book = all[i2];

        writeString(" Choose author ");
        Author[] all2 = authorService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString(" Author " + all2[i].getName());
        }
        int i = readInt() - 1;
        Author author = all2[i];

        bookService.updateAuthor(book.getId(), author); // глянуть потом
    }

    @Override
    public void updatePrice() {
        writeString(" Choose a book ");
        Book[] all = bookService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Title " + all[i].getTitle() + " Description " + all[i].getDescription() + " Author "
                    + all[i].getAuthor() + " Price" + all[i].getPrice());
        }
        int i = readInt() - 1;
        Book book = all[i];
        int id = book.getId();
        writeString(" Enter the new price");
        int newPrice = readInt();
        if (!BookValidator.validPrice(newPrice)){
            writeString(" Invalid price ");
            return;
        }
        bookService.updatePrice(id, newPrice);
    }

    @Override
    public void getAll() {
        Book[] all = bookService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Title " + all[i].getTitle() + " Description " + all[i].getDescription() + " Author "
                    + all[i].getAuthor() + " Price" + all[i].getPrice());
        }
        writeString("Choose book");
        int i = readInt() - 1;
        Book book = all[i];
        writeString("Choose operation: 1 - Open, 2 - Next");
        if (readInt() == 1){
            writeString(" Title " + book.getTitle() + " Description " + book.getDescription() + " Author "
                    + book.getAuthor() + " Price" + book.getPrice());
        }
        writeString("1 - Add to basket, 2 - Next");
        if (readInt() == 1){
            ConsoleApplication.session.getBasket().add(book);
        }
    }

    @Override
    public void getById() {
        writeString(" Choose a book ");
        Book[] all = bookService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Title " + all[i].getTitle() + " Description " + all[i].getDescription() + " Author "
                    + all[i].getAuthor() + " Price" + all[i].getPrice());
        }
        int i = readInt() - 1;
        Book book = all[i];
        int id = book.getId();
        Book byId = bookService.getById(id);
        writeString(" Title " + byId.getTitle() + " Description " + byId.getDescription() + " Author "
                + byId.getAuthor() + " Price" + byId.getPrice());
    }

    @Override
    public void getByTitle() {
        writeString(" Choose a title ");
        String title = readString();
        Book byTitle = bookService.getByTitle(title);
        writeString(" Title " + byTitle.getTitle() + " Author "
                + byTitle.getAuthor());

        writeString("Choose operation: 1 - Open, 2 - Next");
        if (readInt() == 1){
            writeString(" Title " + byTitle.getTitle() + " Description " + byTitle.getDescription() + " Author "
                    + byTitle.getAuthor() + " Price " + byTitle.getPrice());
        }
        writeString("1 - Add to basket, 2 - Next");
        if (readInt() == 1){
            ConsoleApplication.session.getBasket().add(byTitle);
        }
    }

    @Override
    public void getAllByPrice() {
        writeString(" Enter a price ");
        int price = readInt();
        Book[] allByPrice = bookService.getAllByPrice(price);

        writeString("Choose book");
        for (int i = 0; i < allByPrice.length; i++) {
            writeString((i + 1) + " Title " + allByPrice[i].getTitle() + " Author " + allByPrice[i].getAuthor());
        }
        int i = readInt() - 1;
        Book book = allByPrice[i];
        writeString("Choose operation: 1 - Open, 2 - Next");
        if (readInt() == 1){
            writeString(" Title " + book.getTitle() + " Description " + book.getDescription() + " Author "
                    + book.getAuthor() + " Price" + book.getPrice());
        }
        writeString("1 - Add to basket, 2 - Next");
        if (readInt() == 1){
            ConsoleApplication.session.getBasket().add(book);
        }
    }

    @Override
    public void getAllByAuthor() {
        writeString("Choose author");
        Author[] all = authorService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Author: " + all[i].getName());
        }
        int i = readInt() - 1;
        Author author = all[i];


        Book[] allByAuthor = bookService.getAllByAuthor(author);
        writeString(" Choose book ");
        for (int i2 = 0; i2 < allByAuthor.length; i2++) {
            writeString((i + 1) + " Title " + allByAuthor[i2].getTitle() + " Author " + allByAuthor[i2].getAuthor());
        }

        int i2 = readInt() - 1;
        Book book = allByAuthor[i2];
        writeString("Choose operation: 1 - Open, 2 - Next");
        if (readInt() == 1){
            writeString(" Title " + book.getTitle() + " Description " + book.getDescription() + " Author "
                    + book.getAuthor() + " Price" + book.getPrice());
        }
        writeString("1 - Add to basket, 2 - Next");
        if (readInt() == 1){
            ConsoleApplication.session.getBasket().add(book);
        }
    }
    
}
