package com.company.storage.inmemory;

import com.company.entity.Address;
import com.company.storage.AddressStorage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class InMemoryAddressStorage implements AddressStorage {
    private static Address[] addresses = new Address[10];
    private int size;

    @Override
    public void save(Address address) {
        addresses[size] = address;
        address.setId(++size);
    }

    @Override
    public void update(int id, String newStreet) {
        for (int i = 0; i < addresses.length; i++) {
            if (addresses[i] == null) break;
            if (addresses[i].getId() == id){
                addresses[i].setStreet(newStreet);
                break;
            }
        }
    }

    @Override
    public void update(int id, int newHome) {
        for (int i = 0; i < addresses.length; i++) {
            if (addresses[i] == null) break;
            if (addresses[i].getId() == id){
                addresses[i].setHome(newHome);
                break;
            }
        }
    }

    @Override
    public void delete(int id) {
        for (int i = 0; i < addresses.length; i++) {
            if (addresses[i].getId() == id){
                for (int j = i; j <addresses.length - 1; j++) {
                    addresses[j] = addresses[j +1];
                }
                break;
            }
        }
    }

    @Override
    public void delete(Address address) {
        for (int i = 0; i < addresses.length; i++) {
            if (addresses[i].equals(address)){
                for (int j = i; j < addresses.length - 1; j++) {
                    addresses[j] = addresses[j + 1];
                }
                break;
            }
        }
    }

    @Override
    public Address[] getAll() {
        int sizeOfAddress = 0;
        for (int i = 0; i < addresses.length; i++) {
            if (addresses[i] != null){
                sizeOfAddress++;
            }
        }

        Address[] newAddress = new Address[sizeOfAddress];

        for (int j = 0; j < newAddress.length; j++) {
            newAddress[j] = addresses[j];
        }
        return newAddress;
    }

    @Override
    public Address[] getAllByHome(int home) {
        int size = 0;
        for (int i = 0; i < addresses.length; i++) {
            if (addresses[i] == null)break;// добавил
            if (addresses[i].getHome() == home){
                size++;
            }
        }

        Address[] newAddress = new Address[size];

        for (int i = 0, j = 0; i < addresses.length; i++) {
            if (addresses[i] == null)break;//добавил
            if (addresses[i].getHome() == home){
                newAddress[j++] = addresses[i];
            }
        }
        return newAddress;
    }


    @Override
    public Address[] getAllByStreet(String street) {
        int size = 0;
        for (int i = 0; i < addresses.length; i++) {
            if (addresses[i] == null)break;;
            if (addresses[i].getStreet().equals(street)) {
                size++;
            }

        }
        Address[] newAddress = new Address[size];

        for (int i = 0, j = 0; i < addresses.length; i++) {
            if (addresses[i] == null)break;;
            if (addresses[i].getStreet().equals(street)) {
                newAddress[j++] = addresses[i];
            }
        }
        return newAddress;
    }

    @Override
    public Address getById(int id) {
        for (int i = 0; i < addresses.length; i++) {
            if (addresses[i].getId() == id){
                return addresses[i];
            }
        }
        return null;
    }

    @Override
    public boolean contains(int id) {
        for (int i = 0; i < addresses.length; i++) {
            if (addresses[i] == null)break;
            if (addresses[i].getId() == id) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean contains(Address address) {
        for (int i = 0; i < addresses.length; i++) {
            if (addresses[i] == null)break;// добавил
            if (addresses[i].equals(address)){
                return true;
            }
        }
        return false;
    }
}
