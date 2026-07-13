package com.company.storage.inmemory;

import com.company.entity.*;
import com.company.storage.OrderStorage;

import java.util.Arrays;

public class InMemoryOrderStorage implements OrderStorage {
    private static Order[] orders = new Order[10];
    private int size;

    @Override
    public void save(Order order) {
        orders[size++] = order;
        order.setId(size);
    }

    @Override
    public void updateStatus(int id, Status status) {
        for (int i = 0; i < orders.length; i++) {
            if (orders[i] == null) break;
            if (orders[i].getId() == id) {
                orders[i].setStatus(status);
                break;
            }
        }
    }

    @Override
    public void updateType(int id, Type type, Store s, Address a) {
        for (int i = 0; i < orders.length; i++) {
            if (orders[i] == null) break;
            if (orders[i].getId() == id) {
                orders[i].setType(type);
                break;
            }
        }
    }

    @Override
    public void addBook(int id, Book book) {
        for (int i = 0; i < orders.length; i++) {
            if (orders[i] == null) break;
            if (orders[i].getId() == id) {
                Book[] books = orders[i].getBooks();
                Book[] books1 = Arrays.copyOf(books, books.length + 1);
                orders[i].setBooks(books1);// посмотреть потом
                break;
            }
        }
    }

    @Override
    public void deleteBook(int id, Book book) {
        for (int i = 0; i < orders.length; i++) {
            if (orders[i] == null) break;
            if (orders[i].getId() == id) {
                Book[] books = orders[i].getBooks();
                for (int i1 = 0; i1 < books.length; i1++) {
                    if (books[i1].equals(book)) {
                        for (int i2 = i1; i2 < books.length - 1; i2++) {
                            books[i2] = books[i2 + 1];
                        }
                        break;
                    }
                }
                Book[] books1 = Arrays.copyOf(books, books.length - 1);
                orders[i].setBooks(books1);
            }
        }
    }

    @Override
    public void updateAddress(int id, Address address) {
        for (int i = 0; i < orders.length; i++) {
            if (orders[i] == null) break;
            if (orders[i].getId() == id) {
                orders[i].setAddress(address);
                break;
            }
        }
    }

    @Override
    public void updateStore(int id, Store store) {
        for (int i = 0; i < orders.length; i++) {
            if (orders[i] == null) break;
            if (orders[i].getId() == id) {
                orders[i].setStore(store);
                break;
            }
        }
    }

    @Override
    public void deleteById(int id) {
        for (int i = 0; i < orders.length; i++) {
            if (orders[i] == null) break;
            if (orders[i].getId() == id) {
                for (int j = i; j < orders.length - 1; j++) {
                    orders[j] = orders[j + 1];
                }
                break;
            }
        }

    }

    @Override
    public void deleteByOrder(Order order) {
        for (int i = 0; i < orders.length; i++) {
            if (orders[i] == null) break;
            if (orders[i].equals(order)) {
                for (int i1 = i; i1 < orders.length - 1; i1++) {
                    orders[i1] = orders[i1 + 1];
                }
                break;
            }
        }
    }

    @Override
    public Order[] getAll() {
        int size = 0;
        for (int i = 0; i < orders.length; i++) {
            if (orders[i] != null) {
                size++;
            }
        }
        return Arrays.copyOf(orders, size);
    }

    @Override
    public Order[] getAllByUser(User user) {
        int size = 0;
        for (int i = 0; i < orders.length; i++) {
            if (orders[i].getUser().equals(user))
                size++;
        }

        Order[] orders2 = new Order[size];
        for (int i = 0, j = 0; i < orders.length; i++) {
            if (orders[i].getUser().equals(user)) {
                orders2[j++] = orders[i];
            }
        }
        return orders2;
    }

    @Override
    public Order[] getAllByAddress(Address address) {
        int size = 0;
        for (int i = 0; i < orders.length; i++) {
            if (orders[i].getAddress().equals(address)) {
                size++;
            }
        }

        Order[] newOrders = new Order[size];
        for (int i = 0, j = 0; i < orders.length; i++) {
            if (orders[i].getAddress().equals(address)) {
                orders[j++] = orders[i];
            }
        }
        return newOrders;
    }

    @Override
    public Order[] getAllByStore(Store store) {
        int size = 0;
        for (int i = 0; i < orders.length; i++) {
            if (orders[i].getStore().equals(store)) {
                size++;
            }
        }

        Order[] newOrders = new Order[size];
        for (int i = 0, j = 0; i < orders.length; i++) {
            if (orders[i].getStore().equals(store)) {
                orders[j++] = orders[i];
            }
        }
        return newOrders;
    }

    @Override
    public Order[] getAllByStatus(Status status) {
        int size = 0;
        for (int i = 0; i < orders.length; i++) {
            if (orders[i].getStatus().equals(status)) {
                size++;
            }
        }

        Order[] newOrders = new Order[size];
        for (int i = 0, j = 0; i < orders.length; i++) {
            if (orders[i].getStatus().equals(status)) {
                orders[j++] = orders[i];
            }
        }
        return newOrders;
    }

    @Override
    public Order[] getAllByType(Type type) {
        int size = 0;
        for (int i = 0; i < orders.length; i++) {
            if (orders[i].getType().equals(type)) {
                size++;
            }
        }

        Order[] newOrders = new Order[size];
        for (int i = 0, j = 0; i < orders.length; i++) {
            if (orders[i].getType().equals(type)) {
                orders[j++] = orders[i];
            }
        }
        return newOrders;
    }

    @Override
    public Order getById(int id) {
        for (int i = 0; i < orders.length; i++) {
            if (orders[i].getId() == id) {
                return orders[i];
            }
        }
        return null;
    }

    @Override
    public boolean contains(int id) {
        for (int i = 0; i < orders.length; i++) {
            if (orders[i].getId() == id) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean contains(Order order) {
        for (int i = 0; i < orders.length; i++) {
            if (orders[i] == null)break;
            if (orders[i].equals(order)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean contains(Address address) {
        for (int i = 0; i < orders.length; i++) {
            if (orders[i] == null)break;
            if (orders[i].getAddress().equals(address)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean contains(User user) {
        for (int i = 0; i < orders.length; i++) {
            if (orders[i] == null)break;
            if (orders[i].getUser().equals(user)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean contains(Store store) {
        for (int i = 0; i < orders.length; i++) {
            if (orders[i] == null)break;
            if (orders[i].getStore().equals(store)) {
                return true;
            }
        }
        return false;
    }
}
