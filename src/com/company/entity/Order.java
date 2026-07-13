package com.company.entity;

import java.util.Arrays;
import java.util.Objects;

public class Order {
    private int id;
    private User user;
    private Book[] books;
    private Status status = Status.ACTIVE;
    private Type type;

    private Address address;
    private Store store;

    public Order() {
    }

    public Order(int id, User user, Book[] books, Address address) {
        this.id = id;
        this.user = user;
        this.books = books;
        this.address = address;
    }

    public Order(User user, Book[] books, Address address) {
        this.user = user;
        this.books = books;
        this.address = address;
        this.type = Type.DELIVERY;
    }

    public Order(User user, Book[] books, Store store) {
        this.user = user;
        this.books = books;
        this.store = store;
        this.type = Type.PICKUP;
    }

    public Order(int id, User user, Book[] books, Store store) {
        this.id = id;
        this.user = user;
        this.books = books;
        this.store = store;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Book[] getBooks() {
        return books;
    }

    public void setBooks(Book[] books) {
        this.books = books;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public Store getStore() {
        return store;
    }

    public void setStore(Store store) {
        this.store = store;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return Objects.equals(user, order.user) &&
                Arrays.equals(books, order.books) &&
                status == order.status;
    }

    @Override
    public int hashCode() {
        int result = Objects.hash(user, status);
        result = 31 * result + Arrays.hashCode(books);
        return result;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", user=" + user +
                ", books=" + Arrays.toString(books) +
                ", status=" + status +
                ", type=" + type +
                ", address=" + address +
                ", store=" + store +
                '}';
    }
}
