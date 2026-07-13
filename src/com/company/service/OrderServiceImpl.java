package com.company.service;

import com.company.entity.*;
import com.company.storage.AddressStorage;
import com.company.storage.db.DbAddressStorage;
import com.company.storage.db.DbOrderStorage;
import com.company.storage.inmemory.InMemoryOrderStorage;
import com.company.storage.OrderStorage;

public class OrderServiceImpl implements OrderService {

    private OrderStorage orderStorage = new DbOrderStorage();


    @Override
    public boolean save(Order order) {
        if (orderStorage.contains(order)) {
            return false;
        }
        orderStorage.save(order);
        return true;
    }

    @Override
    public void updateStatus(int id, Status status) {
        if (orderStorage.contains(id)){
            orderStorage.updateStatus(id, status);
        }
    }

    @Override
    public void updateType(int id, Type type, Store s, Address a) {
        if (orderStorage.contains(id)){
            orderStorage.updateType(id, type, s, a);
        }
    }

    @Override
    public void addBook(int id, Book book) {
        if (orderStorage.contains(id)){
            orderStorage.addBook(id,book);
        }
    }

    @Override
    public void deleteBook(int id, Book book) {
        if (orderStorage.contains(id)){
            orderStorage.deleteBook(id, book);
        }

    }

    @Override
    public void updateAddress(int id, Address address) {
        if (orderStorage.contains(id)){
            orderStorage.updateAddress(id, address);
        }
    }

    @Override
    public void updateStore(int id, Store store) {
        if (orderStorage.contains(id)){
            orderStorage.updateStore(id, store);
        }
    }

    @Override
    public void deleteById(int id) {
        if (orderStorage.contains(id)){
            orderStorage.deleteById(id);
        }
    }

    @Override
    public void deleteByOrder(Order order) {
        if (orderStorage.contains(order)){
            orderStorage.deleteByOrder(order);
        }
    }

    @Override
    public Order[] getAll() {
        return orderStorage.getAll();
    }

    @Override
    public Order[] getAllByUser(User user) {
        return orderStorage.getAllByUser(user);
    }

    @Override
    public Order[] getAllByAddress(Address address) {
        return orderStorage.getAllByAddress(address);
    }

    @Override
    public Order[] getAllByStore(Store store) {
        return orderStorage.getAllByStore(store);
    }

    @Override
    public Order[] getAllByStatus(Status user) {
        return new Order[0];
    }

    @Override
    public Order[] getAllByType(Type type) {
        return orderStorage.getAllByType(type);
    }

    @Override
    public Order getById(int id) {
        if (orderStorage.contains(id)){
            return orderStorage.getById(id);
        }
        return null;
    }
}
