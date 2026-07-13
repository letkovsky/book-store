package com.company.storage.file;

import com.company.entity.*;
import com.company.storage.OrderStorage;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class FileOrderStorage implements OrderStorage {

    private final String ORDER_PATH = "orders.txt";
    private final String PATTERN = "%d %s %s %d %d %d ";

    @Override
    public void save(Order order) {
        FileWriter fileWriter = null;
        try {
            fileWriter = new FileWriter(ORDER_PATH,true);
            StringBuilder stringBuilder = new StringBuilder(PATTERN);
            List<Object> arg = new ArrayList<>();
            arg.add(incId());
            arg.add(order.getStatus());
            arg.add(order.getType());
            if (order.getType().name().equals("DELIVERY")) {
                arg.add(order.getAddress().getId());
                arg.add(0); // idStore = 0
            } else {
                arg.add(0); // idAddress = 0
                arg.add(order.getStore().getId());
            }
            arg.add(order.getUser().getId());

            Book[] books = order.getBooks();
            for (int i = 0; i < books.length; i++) {
                if (books[i] != null && i != 0) {
                    stringBuilder.append(",");
                }
                arg.add(books[i].getId());
                stringBuilder.append("%d");
            }
            String line = String.format(stringBuilder.toString(), arg.toArray());
            fileWriter.write(line);
            fileWriter.write("\n");

        } catch (IOException e) {

        } finally {
            try {
                fileWriter.close();
            } catch (IOException e) {

            }
        }
    }

    private int incId() {
        List<Order> all = OrderUtil.getAll();
        if (all.size() == 0) return 1;
        return all.get(all.size() - 1).getId() + 1;
    }

    @Override
    public void updateStatus(int id, Status status) {
        List<Order> allOrders = new ArrayList<>(Arrays.asList(getAll()));
        for (Order order : allOrders) {
            if (order.getId() == id){
                order.setStatus(status);
            }
        }
        OrderUtil.writeFile(allOrders.toArray(new Order[0]));
    }

    @Override
    public void updateType(int id, Type type, Store s, Address a) {
        List<Order> allOrders = new ArrayList<>(Arrays.asList(getAll()));
        for (Order order : allOrders) {
            if (order.getId() == id){
                order.setType(type);
                if (type.equals(Type.DELIVERY)) {
                    order.setAddress(a);
                    order.setStore(new Store(0, "", null));
                } else {
                    order.setStore(s);
                    order.setAddress(new Address(0, "", 0));
                }
                break;
            }
        }
        OrderUtil.writeFile(allOrders.toArray(new Order[0]));
    }

    @Override
    public void addBook(int id, Book book) {
        List<Order> all = new ArrayList<>(Arrays.asList(getAll()));
        for (Order order : all) {
            if (order.getId() == id){
                List<Book> allBooks = new ArrayList<>(Arrays.asList(order.getBooks()));
                allBooks.add(book);
                Book[] books = allBooks.toArray(new Book[0]);
                order.setBooks(books);
            }
        }
        OrderUtil.writeFile(all.toArray(new Order[0]));
    }

    @Override
    public void deleteBook(int id, Book book) {
        List<Order> all = new ArrayList<>(Arrays.asList(getAll()));
        for (Order order : all) {
            if (order.getId() == id){
                List<Book> allBooks = new ArrayList<>(Arrays.asList(order.getBooks()));
                allBooks.removeIf(allBook -> allBook.equals(book));
                Book[] books = allBooks.toArray(new Book[0]);
                order.setBooks(books);
            }
        }
        OrderUtil.writeFile(all.toArray(new Order[0]));
    }

    @Override
    public void updateAddress(int id, Address address) {
        List<Order> allOrders = new ArrayList<>(Arrays.asList(getAll()));
        for (Order order : allOrders) {
            if (order.getId() == id){
                order.setAddress(address);
            }
        }
        OrderUtil.writeFile(allOrders.toArray(new Order[0]));
    }

    @Override
    public void updateStore(int id, Store store) {
        List<Order> allOrders = new ArrayList<>(Arrays.asList(getAll()));
        for (Order order : allOrders) {
            if (order.getId() == id){
                order.setStore(store);
            }
        }
        OrderUtil.writeFile(allOrders.toArray(new Order[0]));
    }

    @Override
    public void deleteById(int id) {
        Order[] all = getAll();
        ArrayList<Order> allOrders = new ArrayList<>(Arrays.asList(all));
        Iterator<Order> itr = allOrders.iterator();
        while (itr.hasNext()){
            Order next = itr.next();
            if (next.getId() == id){
                itr.remove();
            }
        }
        OrderUtil.writeFile(allOrders.toArray(new Order[0]));
    }

    @Override
    public void deleteByOrder(Order order) {
        Order[] all = getAll();
        ArrayList<Order> allOrders = new ArrayList<>(Arrays.asList(all));
        allOrders.removeIf(next -> next.equals(order));
        OrderUtil.writeFile(allOrders.toArray(new Order[0]));
    }

    @Override
    public Order[] getAll() {
        return OrderUtil.getAll().toArray(new Order[0]);
    }

    @Override
    public Order[] getAllByUser(User user) {
        ArrayList<Order> all = new ArrayList<>(Arrays.asList(getAll()));
        List<Order> allByUser = new ArrayList<>();
        for (Order order : all) {
            if (order.getUser().equals(user)){
                allByUser.add(order);
            }
        }
        return allByUser.toArray(new Order[0]);
    }

    @Override
    public Order[] getAllByAddress(Address address) {
        ArrayList<Order> all = new ArrayList<>(Arrays.asList(getAll()));
        List<Order> allByAddress = new ArrayList<>();
        for (Order order : all) {
            if (order.getAddress().equals(address)){
                allByAddress.add(order);
            }
        }
        return allByAddress.toArray(new Order[0]);
    }

    @Override
    public Order[] getAllByStore(Store store) {
        ArrayList<Order> all = new ArrayList<>(Arrays.asList(getAll()));
        List<Order> allByStore = new ArrayList<>();
        for (Order order : all) {
            if (order.getStore().equals(store)){
                allByStore.add(order);
            }
        }
        return allByStore.toArray(new Order[0]);
    }

    @Override
    public Order[] getAllByStatus(Status status) {
        ArrayList<Order> all = new ArrayList<>(Arrays.asList(getAll()));
        List<Order> allByStatus = new ArrayList<>();
        for (Order order : all) {
            if (order.getStatus().equals(status)){
                allByStatus.add(order);
            }
        }
        return allByStatus.toArray(new Order[0]);
    }

    @Override
    public Order[] getAllByType(Type type) {
        List<Order> all = new ArrayList<>(Arrays.asList(getAll()));
        List<Order> allByType = new ArrayList<>();
        for (Order order : all) {
            if (order.getType().equals(type)){
                allByType.add(order);
            }
        }
        return allByType.toArray(new Order[0]);
    }

    @Override
    public Order getById(int id) {
        ArrayList<Order> all = new ArrayList<>(Arrays.asList(getAll()));
        for (Order order : all) {
            if (order.getId() == id)return order;
        }
        return null;
    }

    @Override
    public boolean contains(int id) {
        ArrayList<Order> all = new ArrayList<>(Arrays.asList(getAll()));
        for (Order order : all) {
            if (order.getId() == id)return true;
        }
        return false;
    }

    @Override
    public boolean contains(Order order) {
        ArrayList<Order> all = new ArrayList<>(Arrays.asList(getAll()));
        for (Order orders : all) {
            if (orders.equals(order))return true;
        }
        return false;
    }

    @Override
    public boolean contains(Address address) {
        ArrayList<Order> all = new ArrayList<>(Arrays.asList(getAll()));
        for (Order order : all) {
            if (order.getAddress().equals(address))return true;
        }
        return false;
    }

    @Override
    public boolean contains(User user) {
        ArrayList<Order> all = new ArrayList<>(Arrays.asList(getAll()));
        for (Order order : all) {
            if (order.getUser().equals(user))return true;
        }
        return false;
    }

    @Override
    public boolean contains(Store store) {
        ArrayList<Order> all = new ArrayList<>(Arrays.asList(getAll()));
        for (Order order : all) {
            if (order.getStore().equals(store))return true;
        }
        return false;
    }
}


