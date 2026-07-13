package com.company.storage.file;

import com.company.entity.Author;
import com.company.entity.Book;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class BookUtil {

    private static final String BOOKS_PATH_UTIL = "books.txt";
    private static final String SPLIT_REGEXP_UTIL = " ";
    private static final String AUTHORS_PATH_UTIL = "authors.txt";
    private static final String PATTERN_UTIL = "%d %s %s %d %d \n";

    public static List<Book> getAll(){
        List<Book> all = new ArrayList<>();
        BufferedReader bufferedReader = null;
        BufferedReader bufferedReader1 = null;
        try {
            bufferedReader = new BufferedReader(new FileReader(BOOKS_PATH_UTIL));
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                String[] s = line.split(SPLIT_REGEXP_UTIL);
                bufferedReader1 = new BufferedReader(new FileReader(AUTHORS_PATH_UTIL));
                String authorLine;
                Author author = null;
                while ((authorLine = bufferedReader1.readLine()) != null) {
                    String[] s1 = authorLine.split(SPLIT_REGEXP_UTIL);
                    if (Integer.parseInt(s1[0]) == Integer.parseInt(s[3])) {
                        author = new Author(Integer.parseInt(s1[0]), s1[1], s1[2]);
                        break;
                    }
                }
                Book book = new Book(Integer.parseInt(s[0]), s[1], s[2], author, Integer.parseInt(s[4]));
                all.add(book);
            }
        } catch (IOException e) {

        } finally {
            try {
                bufferedReader.close();
                bufferedReader1.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return all;
    }
    protected static void writeFile(Book[] all){
        FileWriter fileWriter = null;
        try {
            fileWriter = new FileWriter(BOOKS_PATH_UTIL);
            for (Book book : all) {
                String format = String.format(PATTERN_UTIL, book.getId(), book.getTitle(), book.getDescription(), book.getAuthor().getId(), book.getPrice());
                fileWriter.write(format);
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
