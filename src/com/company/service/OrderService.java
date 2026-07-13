package com.company.service;

import com.company.entity.*;

public interface OrderService {
    boolean save(Order order);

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

    Order[] getAllByAddress(Address user);

    Order[] getAllByStore(Store user);

    Order[] getAllByStatus(Status user);

    Order[] getAllByType(Type user);

    Order getById(int id);
}
