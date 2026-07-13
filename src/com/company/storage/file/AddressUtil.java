package com.company.storage.file;

import com.company.entity.Address;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class AddressUtil {

    private static final String ADDRESSES_PATH_UTIL = "addresses.txt";
    private static final String SPLIT_REGEX_UTIL = " ";
    private static final String PATTERN_UTIL = "%d %s %d";

    public static List<Address> getAll(){
        List<Address> all = new ArrayList<>();
        BufferedReader bufferedReader = null;
        try {
            bufferedReader = new BufferedReader(new FileReader(ADDRESSES_PATH_UTIL));
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                String[] s = line.split(SPLIT_REGEX_UTIL);
                Address address = new Address(Integer.parseInt(s[0]), s[1], Integer.parseInt(s[2]));
                all.add(address);
            }
        } catch (IOException e) {

        } finally {
            try {
                bufferedReader.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return all;
    }
    protected static void writeFile(Address[] all){
        FileWriter fileWriter = null;
        try {
            fileWriter = new FileWriter(ADDRESSES_PATH_UTIL);
            for (Address address : all) {
                String format = String.format(PATTERN_UTIL, address.getId(), address.getStreet(), address.getHome());
                fileWriter.write(format);
                fileWriter.write("\n");
            }
        } catch (IOException e) {

        } finally {
            try {
                fileWriter.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
