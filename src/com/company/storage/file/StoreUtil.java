package com.company.storage.file;

import com.company.entity.Address;
import com.company.entity.Store;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class StoreUtil {

    private static final String ADDRESSES_PATH_UTIL = "addresses.txt";
    private static final String STORES_UTIL = "stores.txt";
    private static final String PATTERN_UTIL = "%d %s %d \n";
    private static final String SPLIT_REGEX_UTIL = " ";

    public static List<Store> getAll(){
        List<Store> allStores = new ArrayList<>();
        List<Address> allAddresses = new ArrayList<>();
        BufferedReader bufferedReader = null;
        BufferedReader bufferedReader1 = null;
        try {
            bufferedReader1 = new BufferedReader(new FileReader(ADDRESSES_PATH_UTIL));
            String addressesLine;
            while ((addressesLine = bufferedReader1.readLine()) != null){
                String[] s1 = addressesLine.split(SPLIT_REGEX_UTIL);
                Address address = new Address(Integer.parseInt(s1[0]), s1[1], Integer.parseInt(s1[2]));
                allAddresses.add(address);
            }

            bufferedReader = new BufferedReader(new FileReader(STORES_UTIL));
            String line;
            while ((line = bufferedReader.readLine()) != null){
                String[] s = line.split(SPLIT_REGEX_UTIL);
                Address address = null;
                for (Address allAddress : allAddresses) {
                    if (allAddress.getId() == Integer.parseInt(s[2])){
                        address = allAddress;
                    }
                }
                Store store = new Store(Integer.parseInt(s[0]), s[1], address);
                allStores.add(store);

            }
        } catch (IOException e){

        } finally {
            try {
                bufferedReader.close();
                bufferedReader1.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return allStores;
    }
    protected static void writeFile(Store[] allStore){
        FileWriter fileWriter = null;
        try {
            fileWriter = new FileWriter(STORES_UTIL);
            for (Store store : allStore) {
                String format = String.format(PATTERN_UTIL, store.getId(), store.getTitle(), store.getAddress().getId());
                fileWriter.write(format);
            }
        } catch (IOException e){

        } finally {
            try {
                fileWriter.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
