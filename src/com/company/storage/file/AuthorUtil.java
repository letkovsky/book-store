package com.company.storage.file;

import com.company.entity.Author;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class AuthorUtil {

    private static final String AUTHOR_PATH_UTIL = "authors.txt";
    private static final String SPLIT_REGEXP_UTIL = " ";
    private static final String PATTERN_UTIL = "%d %s %s \n";


    public static List<Author> getAll(){
        List<Author> all = new ArrayList<>();
        BufferedReader bufferedReader = null;
        try {
            bufferedReader = new BufferedReader(new FileReader(AUTHOR_PATH_UTIL));
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                String[] s = line.split(SPLIT_REGEXP_UTIL);
                Author author = new Author(Integer.parseInt(s[0]), s[1], s[2]);
                all.add(author);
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

    protected static void writeFile(Author[] all){
        FileWriter fileWriter = null;
        try {
            fileWriter = new FileWriter(AUTHOR_PATH_UTIL);
            for (int i = 0; i < all.length; i++) {
                if (all[i] == null) {
                    break;
                }
                String format = String.format(PATTERN_UTIL, all[i].getId(), all[i].getName(), all[i].getDescription());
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
