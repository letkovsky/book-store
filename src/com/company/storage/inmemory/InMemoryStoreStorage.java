package com.company.storage.inmemory;

import com.company.entity.Address;
import com.company.entity.Store;
import com.company.storage.StoreStorage;

import java.util.Arrays;

public class InMemoryStoreStorage implements StoreStorage {

    private static Store[] stores = new Store[10];
    private int size;

    @Override
    public void save(Store store) {
        stores[size] = store;
        store.setId(++size);
    }

    @Override
    public void updateTitle(int id, String title) {
        for (int i = 0; i < stores.length; i++) {
            if (stores[i] == null)break;
            if (stores[i].getId() == id){
                stores[i].setTitle(title);
            }
        }
    }

    @Override
    public void updateAddress(int id, Address address) {
        for (int i = 0; i < stores.length; i++) {
            if (stores[i] == null)break;
            if (stores[i].getId() == id){
                stores[i].setAddress(address);
            }
        }
    }

    @Override
    public void deleteById(int id) {
        for (int i = 0; i < stores.length; i++) {
            if (stores[i] == null)break;
            if (stores[i].getId() == id){
                for (int j = i; j < stores.length - 1; j++) {
                    stores[j] = stores[j + 1];
                }
                break;
            }
        }
    }

    @Override
    public void deleteByTitle(String title) {
        for (int i = 0; i < stores.length; i++) {
            if (stores[i] == null)break;
            if (stores[i].getTitle().equals(title)){
                for (int j = i; j < stores.length - 1; j++) {
                    stores[j] = stores[j + 1];
                }
                break;
            }
        }
    }

    @Override
    public Store[] getAll() {
        int size = 0;
        for (int i = 0; i < stores.length; i++) {
            if (stores[i] != null){
                size++;
            }
        }

        return Arrays.copyOf(this.stores, size);// потом посмотреть
    }

    @Override
    public Store getById(int id) {
        for (int i = 0; i < stores.length; i++) {
            if (stores[i] == null)break;
            if (stores[i].getId() == id){
                return stores[i];
            }
        }
        return null;
    }

    @Override
    public Store getByAddress(Address address) {
        for (int i = 0; i < stores.length; i++) {
            if (stores[i] == null) break;
            if (stores[i].getAddress().equals(address)) {
                return stores[i];
            }
        }
        return null;
    }

    @Override
    public Store getByTitle(String title) {
        for (int i = 0; i < stores.length; i++) {
            if (stores[i] == null)break;
            if (stores[i].getTitle().equals(title)){
                return stores[i];
            }
        }
        return null;
    }

    @Override
    public boolean contains(String title) {
        for (int i = 0; i < stores.length; i++) {
            if (stores[i] == null)break;
            if (stores[i].getTitle().equals(title)){
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean contains(int id) {
        for (int i = 0; i < stores.length; i++) {
            if (stores[i] == null)break;
            if (stores[i].getId() == id){
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean contains(Address address) {
        for (int i = 0; i < stores.length; i++) {
            if (stores[i] == null)break;
            if (stores[i].getAddress().equals(address)){
                return true;
            }
        }
        return false;
    }
}
