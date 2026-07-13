package com.company.storage;

import com.company.entity.Address;

public interface AddressStorage {
    void save(Address address);

    void update(int id, String newStreet);

    void update(int id, int newHome);

    void delete(int id);

    void delete(Address address);

    Address[] getAll();

    Address[] getAllByHome(int home);

    Address[] getAllByStreet(String street);

    Address getById(int id);

    boolean contains(int id);

    boolean contains(Address address);

}
