package com.company.storage.file;

import com.company.entity.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class OrderUtil {

    private static final String ORDERS_PATH_UTIL = "orders.txt";
    private static final String SPLIT_REGEX_UTIL = " ";
    private static final String SPLIT_REGEX_BOOKS_ID_UTIL = ",";
    private static final String PATTERN_UTIL = "%d %s %s %d %d %d ";

    public static List<Order> getAll(){
        ArrayList<Order> allOrders = new ArrayList<>();
        BufferedReader bufferedReader = null;
        List<User> allUsers = UserUtil.getAll();
        List<Address> allAddresses = AddressUtil.getAll();
        List<Book> allBooks = BookUtil.getAll();
        List<Store> allStores = StoreUtil.getAll();

        try {
            bufferedReader = new BufferedReader(new FileReader(ORDERS_PATH_UTIL));
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                String[] s = line.split(SPLIT_REGEX_UTIL);
                if (s[2].equals("DELIVERY")) {
                    User user = null;
                    Address address = null;
                    List<Book> books = new ArrayList<>();
                    for (User allUser : allUsers) {
                        if (allUser.getId() == Integer.parseInt(s[5])) {
                            user = allUser;
                        }
                    }
                    for (Address allAddress : allAddresses) {
                        if (allAddress.getId() == Integer.parseInt(s[3])) {
                            address = allAddress;
                        }
                    }
                    String[] splitBooks = s[6].split(SPLIT_REGEX_BOOKS_ID_UTIL);
                    for (String splitBook : splitBooks) {
                        for (Book allBook : allBooks) {
                            if (Integer.parseInt(splitBook) == allBook.getId()) {
                                books.add(allBook);
                            }
                        }
                    }
                    Order order1 = new Order(Integer.parseInt(s[0]), user, books.toArray(new Book[0]), address);
                    order1.setStore(new Store(0, "", null));
                    Order order = order1;
                    order.setType(Type.DELIVERY);
                    allOrders.add(order);

                } else {
                    User user1 = null;
                    Store store = null;
                    List<Book> books1 = new ArrayList<>();
                    for (User allUser : allUsers) {
                        if (allUser.getId() == Integer.parseInt(s[5])) {
                            user1 = allUser;
                        }
                    }
                    for (Store allStore : allStores) {
                        if (Integer.parseInt(s[4]) == allStore.getId()) {
                            store = allStore;
                        }
                    }

                    String[] splitBooks = s[6].split(SPLIT_REGEX_BOOKS_ID_UTIL);
                    for (String splitBook : splitBooks) {
                        for (Book allBook : allBooks) {
                            if (Integer.parseInt(splitBook) == allBook.getId()) {
                                books1.add(allBook);
                            }
                        }
                    }
                    Order order = new Order(Integer.parseInt(s[0]), user1, books1.toArray(new Book[0]), store);
                    order.setAddress(new Address(0, "", 0));
                    Order order1 = order;
                    order1.setType(Type.PICKUP);
                    allOrders.add(order1);
                }
            }

        } catch (IOException e) {

        } finally {
            try {
                bufferedReader.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return allOrders;
    }
    protected static void writeFile(Order[] allOrders){
        FileWriter fileWriter = null;
        try {
            fileWriter = new FileWriter(ORDERS_PATH_UTIL);
            for (Order orders : allOrders) {
                String format = PATTERN_UTIL;

                StringBuilder stringBuilder = new StringBuilder(format);
                List<Object> arg = new ArrayList<>();

                arg.add(orders.getId());
                arg.add(orders.getStatus());
                arg.add(orders.getType());
                arg.add(orders.getAddress().getId());
                arg.add(orders.getStore().getId());
                arg.add(orders.getUser().getId());

                Book[] books = orders.getBooks();
                for (int i = 0; i < books.length; i++) {
                    if (books[i] != null && i != 0) {
                        stringBuilder.append(SPLIT_REGEX_BOOKS_ID_UTIL);
                    }
                    arg.add(books[i].getId());
                    stringBuilder.append("%d");
                }
                String line = String.format(stringBuilder.toString(), arg.toArray());

                fileWriter.write(line);
                fileWriter.write("\n");
            }
        } catch (IOException e) {

        } finally {
            try {
                fileWriter.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
