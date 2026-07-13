package com.company.storage.file;

import com.company.entity.Address;
import com.company.entity.Store;
import com.company.storage.StoreStorage;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FileStoreStorage implements StoreStorage {

    private final String STORES_PATH = "stores.txt";
    private final String PATTERN = "%d %s %d \n";

    public static void main(String[] args) {
        FileStoreStorage fileStoreStorage = new FileStoreStorage();
        FileAddressStorage fileAddressStorage = new FileAddressStorage();
        Address byId = fileAddressStorage.getById(2);
        Store store = new Store("test5", byId);
        System.out.println(Arrays.toString(fileStoreStorage.getAll()));
        System.out.println(fileStoreStorage.getById(3));
    }

    @Override
    public void save(Store store) {
        FileWriter fileWriter = null;
        try {
            fileWriter = new FileWriter(STORES_PATH,true);
            String format = String.format(PATTERN, incId(), store.getTitle(), store.getAddress().getId());
            fileWriter.write(format);
        } catch (IOException e){

        } finally {
            try {
                fileWriter.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private int incId() {
        List<Store> all = StoreUtil.getAll();
        if (all.size() == 0) return 1;
        return all.get(all.size() - 1).getId() + 1;
    }


    @Override
    public void updateTitle(int id, String title) {
        ArrayList<Store> allStore = new ArrayList<>(Arrays.asList(getAll()));
        for (Store store : allStore) {
            if (store.getId() == id){
                store.setTitle(title);
                break;
            }
        }
        StoreUtil.writeFile(allStore.toArray(new Store[0]));
    }

    @Override
    public void updateAddress(int id, Address address) {
        ArrayList<Store> allStore = new ArrayList<>(Arrays.asList(getAll()));
        for (Store store : allStore) {
            if (store.getId() == id){
                store.setAddress(address);
                break;
            }
        }
        StoreUtil.writeFile(allStore.toArray(new Store[0]));
    }

    @Override
    public void deleteById(int id) {
        ArrayList<Store> allStore = new ArrayList<>(Arrays.asList(getAll()));
        for (Store store : allStore) {
            if (store.getId() == id){
                allStore.remove(store);
                break;
            }
        }
        StoreUtil.writeFile(allStore.toArray(new Store[0]));
    }

    @Override
    public void deleteByTitle(String title) {
        ArrayList<Store> allStore = new ArrayList<>(Arrays.asList(getAll()));
        for (Store store : allStore) {
            if (store.getTitle().equals(title)){
                allStore.remove(store);
                break;
            }
        }
        StoreUtil.writeFile(allStore.toArray(new Store[0]));
    }

    @Override
    public Store[] getAll() {
        return StoreUtil.getAll().toArray(new Store[0]);
    }

    @Override
    public Store getById(int id) {
        ArrayList<Store> allStore = new ArrayList<>(Arrays.asList(getAll()));
        for (Store store : allStore) {
            if (store.getId() == id) return store;
        }
        return null;
    }

    @Override
    public Store getByAddress(Address address) {
        ArrayList<Store> allStore = new ArrayList<>(Arrays.asList(getAll()));
        for (Store store : allStore) {
            if (store.getAddress().equals(address)) return store;
        }
        return null;
    }

    @Override
    public Store getByTitle(String title) {
        ArrayList<Store> allStore = new ArrayList<>(Arrays.asList(getAll()));
        for (Store store : allStore) {
            if (store.getTitle().equals(title)) return store;
        }
        return null;
    }

    @Override
    public boolean contains(String title) {
        ArrayList<Store> allStore = new ArrayList<>(Arrays.asList(getAll()));
        for (Store store : allStore) {
            if (store.getTitle().equals(title)) return true;
        }
        return false;
    }

    @Override
    public boolean contains(int id) {
        ArrayList<Store> allStore = new ArrayList<>(Arrays.asList(getAll()));
        for (Store store : allStore) {
            if (store.getId() == id) return true;
        }
        return false;
    }

    @Override
    public boolean contains(Address address) {
        ArrayList<Store> allStore = new ArrayList<>(Arrays.asList(getAll()));
        for (Store store : allStore) {
            if (store.getAddress().equals(address)) return true;
        }
        return false;
    }
}
