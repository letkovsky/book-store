package com.company.service;

import com.company.entity.Address;
import com.company.entity.Store;
import com.company.storage.db.DbStoreStorage;
import com.company.storage.inmemory.InMemoryStoreStorage;
import com.company.storage.StoreStorage;

public class StoreServiceImpl implements StoreService {

    private StoreStorage storeStorage = new DbStoreStorage();

    @Override
    public boolean save(Store store) {
        if (storeStorage.contains(store.getTitle())) {// потом посмотреть
            return false;
        }
        storeStorage.save(store);
        return true;
    }

    @Override
    public void updateTitle(int id, String title) {
        if (storeStorage.contains(id)) {
            if (storeStorage.contains(title)) {
                return;
            }
            storeStorage.updateTitle(id, title);
        }
    }

    @Override
    public void updateAddress(int id, Address address) {
        if (storeStorage.contains(id)) {
            if (storeStorage.contains(address)) {
                return;
            }
            storeStorage.updateAddress(id, address);
        }
    }

    @Override
    public void deleteById(int id) {
        if (storeStorage.contains(id)) {
            storeStorage.deleteById(id);
        }
    }

    @Override
    public void deleteByTitle(String title) {
        if (storeStorage.contains(title)) {
            storeStorage.deleteByTitle(title);
        }
    }

    @Override
    public Store[] getAll() {
        return storeStorage.getAll();
    }

    @Override
    public Store getById(int id) {
        if (storeStorage.contains(id)) {
            return storeStorage.getById(id);
        }
        return null;
    }

    @Override
    public Store getByAddress(Address address) {
        if (storeStorage.contains(address)) {
            return storeStorage.getByAddress(address);
        }
        return null;
    }

    @Override
    public Store getByTitle(String title) {
        if (storeStorage.contains(title)) {
            return storeStorage.getByTitle(title);
        }
        return null;
    }
}
