package com.company.console.action;

import com.company.console.ConsoleApplication;
import com.company.console.vlidator.AddressValidator;
import com.company.entity.*;
import com.company.service.*;

import java.util.Arrays;

import static com.company.console.util.ConsoleReader.readInt;
import static com.company.console.util.ConsoleReader.readString;
import static com.company.console.util.ConsoleWriter.writeString;

public class ConsoleOrderAction implements OrderAction {
    private OrderService orderService = new OrderServiceImpl();
    private StoreService storeService = new StoreServiceImpl();
    private BookService bookService = new BookServiceImpl();

    @Override
    public void save() {
        writeString(" Choose type ");
        Type[] values = Type.values();
        for (int i = 0; i < values.length; i++) {
            writeString((i + 1) + "Type:" + values[i]);
        }
        int i = readInt() - 1;
        Type type = values[i];

        User user = ConsoleApplication.session.getUser();
        Book[] all = ConsoleApplication.session.getBasket().getAll();

        switch (type) {
            case PICKUP:
                writeString("Choose store");
                Store[] all1 = storeService.getAll();
                for (int i1 = 0; i1 < all1.length; i1++) {
                    writeString((i1 + 1) + "Store :" + all1[i1].getTitle());
                }
                int i1 = readInt() - 1;
                Store store = all1[i1];
                orderService.save(new Order(user, all, store));
                break;
            case DELIVERY:
                writeString(" Enter street ");
                String street = readString();
                if (!AddressValidator.validStreet(street)){
                    writeString(" Invalid street ");
                    return;
                }
                writeString(" Enter home ");
                int home = readInt();
                if (!AddressValidator.validHome(home)){
                    writeString(" Invalid home");
                    return;
                }
                Address address = new Address(street, home);
                orderService.save(new Order(user, all, address));
                break;
        }


    }

    @Override
    public void updateStatus() {
        Order[] all = orderService.getAll();
        writeString(" Choose order ");
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Order :" + all[i].getUser());
        }
        int i1 = readInt() - 1;
        Order order = all[i1];
        int id = order.getId();

        writeString(" Choose status ");
        Status[] values = Status.values();
        for (int i = 0; i < values.length; i++) {
            writeString((i + 1) + " Status: " + values[i]);
        }
        int i = readInt() - 1;
        Status status = values[i];
        orderService.updateStatus(id, status);


    }

    @Override
    public void updateType() {
        Order[] all = orderService.getAll();
        writeString(" Choose order ");
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Order :" + all[i].getUser());
        }
        int i1 = readInt() - 1;
        Order order = all[i1];
        int id = order.getId();


        writeString(" Choose type ");
        Type[] values = Type.values();
        for (int i = 0; i < values.length; i++) {
            writeString((i + 1) + "Type:" + values[i]);
        }
        int i = readInt() - 1;
        Type type = values[i];
        orderService.updateType(id, type, null, null);

    }

    @Override
    public void addBook() {
        Order[] all = orderService.getAll();
        writeString(" Choose order ");
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Order :" + all[i].getUser());
        }
        int i1 = readInt() - 1;
        Order order = all[i1];
        writeString(" Choose book ");
        Book[] books = bookService.getAll();
        for (int i = 0; i < books.length; i++) {
            writeString((i + 1)
                    + " Title: "
                    + books[i].getTitle()
                    + " Author: "
                    + books[i].getAuthor()
                    + " Description: "
                    + books[i].getDescription()
                    + " Price: "
                    + books[i].getPrice());
        }
        int i = readInt() - 1;
        Book book = books[i];
        orderService.addBook(order.getId(), book);
    }

    @Override
    public void deleteBook() {
        Order[] all = orderService.getAll();
        writeString(" Choose order ");
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Order :" + all[i].getUser());
        }
        int i1 = readInt() - 1;
        Order order = all[i1];
        Book[] books = order.getBooks();
        writeString(" Choose book for remove ");
        for (int i = 0; i < books.length; i++) {
            writeString((i + 1)
                    + " Title: "
                    + books[i].getTitle()
                    + " Author: "
                    + books[i].getAuthor()
                    + " Description: "
                    + books[i].getDescription()
                    + " Price: "
                    + books[i].getPrice());
        }
        int i = readInt() - 1;
        Book book = books[i];
        orderService.deleteBook(order.getId(), book);



    }

    @Override
    public void updateAddress() {
        Order[] all = orderService.getAll();
        writeString(" Choose order ");
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Order :" + all[i].getUser());
        }
        int i1 = readInt() - 1;
        Order order = all[i1];
        int id = order.getId();

        writeString(" Enter street ");
        String street = readString();
        if (!AddressValidator.validStreet(street)){
            writeString(" Invalid street ");
            return;
        }
        writeString(" Enter home ");
        int home = readInt();
        if (!AddressValidator.validHome(home)){
            writeString(" Invalid home");
            return;
        }
        Address address = new Address(street, home);

        orderService.updateAddress(id, address);
    }

    @Override
    public void updateStore() {
        Order[] all = orderService.getAll();
        writeString(" Choose order ");
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Order :" + all[i].getUser());
        }
        int i1 = readInt() - 1;
        Order order = all[i1];
        int id = order.getId();

        Store[] all1 = storeService.getAll();
        for (int i = 0; i < all1.length; i++) {
            writeString((i + 1) + "Store:" + all1[i].getTitle());
        }
        int i = readInt() - 1;
        Store store = all1[i];
        orderService.updateStore(id, store);

    }

    @Override
    public void deleteById() {
        Order[] all = orderService.getAll();
        writeString(" Choose order ");
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Order :" + all[i].getUser());
        }
        int i1 = readInt() - 1;
        Order order = all[i1];
        int id = order.getId();
        orderService.deleteById(id);

    }

    @Override
    public void deleteByOrder() {
        Order[] all = orderService.getAll();
        writeString(" Choose order ");
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Order :" + all[i].getUser());
        }
        int i1 = readInt() - 1;
        Order order = all[i1];
        orderService.deleteByOrder(order);

    }

    @Override
    public void getAll() {
        Order[] all = orderService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Order :" + all[i].getUser());
        }
    }

    @Override
    public void getAllByUser() {
        Order[] all = orderService.getAll();
        writeString(" Choose order ");
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Order :" + all[i].getUser());
        }
        int i1 = readInt() - 1;
        Order order = all[i1];
        User user = order.getUser();
        Order[] allByUser = orderService.getAllByUser(user);
        for (int i = 0; i < allByUser.length; i++) {
            writeString((i + 1) + " Order :" + allByUser[i].getUser());
        }
    }

    @Override
    public void getAllByUserForUser() {
        Order[] allByUser = orderService.getAllByUser(ConsoleApplication.session.getUser());
        for (int i = 0; i < allByUser.length; i++) {
            writeString((i + 1) + " Order :" + allByUser[i].getUser() + " " + Arrays.toString(allByUser[i].getBooks()));
        }
    }

    @Override
    public void getAllByAddress() {
        Order[] all = orderService.getAll();
        writeString(" Choose order ");
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Order :" + all[i].getUser());
        }
        int i1 = readInt() - 1;
        Order order = all[i1];
        Address address = order.getAddress();
        orderService.getAllByAddress(address);

    }

    @Override
    public void getAllByStore() {
        Order[] all = orderService.getAll();
        writeString(" Choose order ");
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Order :" + all[i].getUser());
        }
        int i1 = readInt() - 1;
        Order order = all[i1];
        Store store = order.getStore();
        orderService.getAllByStore(store);

    }

    @Override
    public void getAllByStatus() {
        Order[] all = orderService.getAll();
        writeString(" Choose order ");
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Order :" + all[i].getUser());
        }
        int i1 = readInt() - 1;
        Order order = all[i1];
        Status status = order.getStatus();
        orderService.getAllByStatus(status);

    }

    @Override
    public void getAllByType() {
        Order[] all = orderService.getAll();
        writeString(" Choose order ");
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Order :" + all[i].getUser());
        }
        int i1 = readInt() - 1;
        Order order = all[i1];
        Type type = order.getType();
        orderService.getAllByType(type);
    }

    @Override
    public void getById() {
        Order[] all = orderService.getAll();
        writeString(" Choose order ");
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Order :" + all[i].getUser());
        }
        int i1 = readInt() - 1;
        Order order = all[i1];
        int id = order.getId();
        orderService.getById(id);
    }
}
