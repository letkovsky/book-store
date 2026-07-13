package com.company.service;

import com.company.entity.Address;
import com.company.storage.AddressStorage;
import com.company.storage.db.DbAddressStorage;
import com.company.storage.file.FileAddressStorage;
import com.company.storage.inmemory.InMemoryAddressStorage;

public class AddressServiceImpl implements AddressService {
    private AddressStorage addressStorage = new DbAddressStorage();

    @Override
    public boolean save(Address address) {
        if (addressStorage.contains(address)) {
            return false;
        }
        addressStorage.save(address);
        return true;
    }

    @Override
    public void update(int id, String newStreet) {
        if (addressStorage.contains(id)) {
            Address byId = addressStorage.getById(id);
            Address test = new Address(newStreet, byId.getHome());
            if (addressStorage.contains(test)) {
                return;
            }
            addressStorage.update(id, newStreet);
        }
    }

    @Override
    public void update(int id, int newHome) {
        if (addressStorage.contains(id)) {
            Address byId = addressStorage.getById(id);
            Address test = new Address(byId.getStreet(), newHome);
            if (addressStorage.contains(test)) {
                return;
            }
            addressStorage.update(id, newHome);
        }
    }

    @Override
    public void delete(int id) {
        if (addressStorage.contains(id)) {
            addressStorage.delete(id);
        }
    }

    @Override
    public void delete(Address address) {
        if (addressStorage.contains(address)) {
            addressStorage.delete(address);
        }
    }

    @Override
    public Address[] getAll() {
        return addressStorage.getAll();
    }

    @Override
    public Address[] getAllByHome(int home) {
        return addressStorage.getAllByHome(home);
    }

    @Override
    public Address[] getAllByStreet(String street) {
        return addressStorage.getAllByStreet(street);
    }

    @Override
    public Address getById(int id) {
        if (addressStorage.contains(id)) {
            return addressStorage.getById(id);
        }
        return null;
    }
}
