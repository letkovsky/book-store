package com.company.storage;

import com.company.entity.*;

public interface OrderStorage {
    void save(Order order);

    void updateStatus(int id, Status status);

    void updateType(int id, Type type, Store s, Address a);

    void addBook(int id, Book book);

    void deleteBook(int id, Book book);

    void updateAddress(int id, Address address);

    void updateStore(int id, Store store);

    void deleteById(int id);

    void deleteByOrder(Order order);

    Order[] getAll();

    Order[] getAllByUser(User user);

    Order[] getAllByAddress(Address address);

    Order[] getAllByStore(Store store);

    Order[] getAllByStatus(Status status);

    Order[] getAllByType(Type type);

    Order getById(int id);

    boolean contains(int id);

    boolean contains(Order order);

    boolean contains(Address address);

    boolean contains(User user);

    boolean contains(Store store);

}
