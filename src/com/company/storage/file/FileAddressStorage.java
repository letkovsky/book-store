package com.company.storage.file;

import com.company.entity.Address;
import com.company.storage.AddressStorage;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FileAddressStorage implements AddressStorage {

    private final String ADDRESSES_PATH = "addresses.txt";
    private final String PATTERN = "%d %s %d";
    private final String SPLIT_REGEXP = " ";

    @Override
    public void save(Address address) {
        FileWriter fileWriter = null;
        try {
            fileWriter = new FileWriter(ADDRESSES_PATH, true);
            String format = String.format(PATTERN, incId(), address.getStreet(), address.getHome());
            fileWriter.write(format);
            fileWriter.write("\n");
        } catch (IOException e) {

        } finally {
            try {
                fileWriter.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private int incId() {
        List<Address> all = AddressUtil.getAll();
        if (all.size() == 0) return 1;
        return all.get(all.size() - 1).getId() + 1;
    }

    @Override
    public void update(int id, String newStreet) {

        Address[] all = getAll();
        for (Address address : all) {
            if (address.getId() == id) {
                address.setStreet(newStreet);
                break;
            }
        }
        AddressUtil.writeFile(all);
    }

    @Override
    public void update(int id, int newHome) {

        Address[] all = getAll();
        for (Address address : all) {
            if (address.getId() == id) {
                address.setHome(newHome);
                break;
            }
        }
        AddressUtil.writeFile(all);
    }

    @Override
    public void delete(int id) {
        Address[] all = getAll();
        for (int i = 0; i < all.length; i++) {
            if (all[i].getId() == id){
                for (int j = i; j < all.length - 1; j++) {
                    all[j] = all[j + 1];
                }
                all[all.length - 1] = null;
            }
        }
        AddressUtil.writeFile(all);
    }

    @Override
    public void delete(Address address) {
        Address[] all = getAll();
        for (int i = 0; i < all.length; i++) {
            if (all[i].equals(address)){
                for (int j = i; j < all.length; j++) {
                    all[j] = all[j + 1];
                }
                all[all.length - 1] = null;
            }
        }
        AddressUtil.writeFile(all);
    }

    @Override
    public Address[] getAll() {
        return AddressUtil.getAll().toArray(new Address[0]);
    }

    @Override
    public Address[] getAllByHome(int home) {
        List<Address> all = new ArrayList<>();
        BufferedReader bufferedReader = null;
        try {
            bufferedReader = new BufferedReader(new FileReader(ADDRESSES_PATH));
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                String[] s = line.split(SPLIT_REGEXP);
                if (Integer.parseInt(s[2]) == home){
                    Address address = new Address(Integer.parseInt(s[0]), s[1], Integer.parseInt(s[2]));
                    all.add(address);
                }
            }
        } catch (IOException e) {

        } finally {
            try {
                bufferedReader.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return all.toArray(new Address[0]);
    }

    @Override
    public Address[] getAllByStreet(String street) {
        List<Address> all = new ArrayList<>();
        BufferedReader bufferedReader = null;
        try {
            bufferedReader = new BufferedReader(new FileReader(ADDRESSES_PATH));
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                String[] s = line.split(SPLIT_REGEXP);
                if (s[1].equals(street)){
                    Address address = new Address(Integer.parseInt(s[0]), s[1], Integer.parseInt(s[2]));
                    all.add(address);
                }
            }
        } catch (IOException e) {

        } finally {
            try {
                bufferedReader.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return all.toArray(new Address[0]);
    }

    @Override
    public Address getById(int id) {
        BufferedReader bufferedReader = null;
        try {
            bufferedReader = new BufferedReader(new FileReader(ADDRESSES_PATH));
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                String[] s = line.split(SPLIT_REGEXP);
                if (Integer.parseInt(s[0]) == id){
                    Address address = new Address(Integer.parseInt(s[0]), s[1], Integer.parseInt(s[2]));
                    return address;
                }
            }
        } catch (IOException e) {

        } finally {
            try {
                bufferedReader.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return null;
    }

    @Override
    public boolean contains(int id) {
        Address[] all = getAll();
        for (int i = 0; i < all.length; i++) {
            if (all[i].getId() == id){
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean contains(Address address) {
        Address[] all = getAll();
        for (int i = 0; i < all.length; i++) {
            if (all[i].equals(address)){
                return true;
            }
        }
        return false;
    }
}
