package com.company.console.action;

public interface OrderAction {
    void save();

    void updateStatus();

    void updateType();

    void addBook();

    void deleteBook();

    void updateAddress();

    void updateStore();

    void deleteById();

    void deleteByOrder();

    void getAll();

    void getAllByUser();

    void getAllByUserForUser();

    void getAllByAddress();

    void getAllByStore();

    void getAllByStatus();

    void getAllByType();

    void getById();
}
