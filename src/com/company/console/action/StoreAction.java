package com.company.console.action;

import com.company.entity.Address;
import com.company.entity.Store;

public interface StoreAction {
    void save();

    void updateTitle();

    void updateAddress();

    void deleteById();

    void deleteByTitle();

    void getAll();

    void getById();

    void getByAddress();

    void getByTitle();
}
