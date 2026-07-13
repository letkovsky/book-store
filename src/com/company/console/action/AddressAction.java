package com.company.console.action;

import com.company.entity.Address;

public interface AddressAction {
    void save();

    void updateByNewStreet();

    void updateByNewHome();

    void deleteById();

    void deleteByAddress();

    void getAll();

    void getAllByHome();

    void getAllByStreet();

    void getById();
}
