package com.company.storage.file;

import com.company.entity.Author;
import com.company.service.AuthorService;
import com.company.storage.AuthorStorage;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//FileBookStorage
public class FileAuthorStorage implements AuthorStorage {

    private final String AUTHORS_PATH = "authors.txt";
    private final String PATTERN = "%d %s %s";

    public static void main(String[] args) {
//        Author author = new Author("Lev","Tolstoi");
//        Author author1 = new Author("Lev2","Tolstoi2");
//        Author author2 = new Author("Lev3","Tolstoi3");
        FileAuthorStorage fileAuthorStorage = new FileAuthorStorage();
//        fileAuthorStorage.save(author);
//        fileAuthorStorage.save(author1);
//        fileAuthorStorage.save(author2);


        System.out.println(Arrays.toString(fileAuthorStorage.getAll()));
        System.out.println(fileAuthorStorage.getById(3));
    }

    @Override
    public void save(Author author) {
        FileWriter fileWriter = null;
        try {
            fileWriter = new FileWriter(AUTHORS_PATH,true);
            String format = String.format(PATTERN, incId(), author.getName(), author.getDescription());
            fileWriter.write(format);
            fileWriter.write("\n");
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
        List<Author> all = AuthorUtil.getAll();
        if (all.size() == 0) return 1;
        return all.get(all.size() - 1).getId() + 1;
    }

    @Override
    public void updateName(int id, String name) {
        Author[] all = getAll();
        for (int i = 0; i < all.length; i++) {
            if (all[i].getId() == id){
               all[i].setName(name);
               break;
            }
        }
        AuthorUtil.writeFile(all);
    }

    @Override
    public void updateDescription(int id, String description) {
        Author[] all = getAll();

        for (int i = 0; i < all.length; i++) {
            if (all[i].getId() == id){
                all[i].setDescription(description);
                break;
            }
        }
        AuthorUtil.writeFile(all);
    }

    @Override
    public void delete(int id) {
        Author[] all = getAll();
        for (int i = 0; i < all.length; i++) {
            if (all[i].getId() == id){
                for (int j = i; j < all.length - 1; j++) {
                    all[j] = all[j + 1];
                }
                all[all.length - 1] = null;
                break;
            }
        }
        AuthorUtil.writeFile(all);
    }

    @Override
    public void delete(String name) {
        Author[] all = getAll();

        for (int i = 0; i < all.length; i++) {
            if (all[i].getName().equals(name)){
                for (int j = i; j < all.length - 1; j++) {
                    all[j] = all[j + 1];
                }
                all[all.length - 1] = null;
                break;
            }
        }
        AuthorUtil.writeFile(all);
    }

    @Override
    public Author[] getAll() {
        return AuthorUtil.getAll().toArray(new Author[0]);
    }

    @Override
    public Author getById(int id) {
        Author[] all = getAll();
        for (int i = 0; i < all.length; i++) {
            if (all[i].getId() == id){
                return all[i];
            }
        }
        return null;
    }

    @Override
    public Author getByName(String name) {
        Author[] all = getAll();
        for (int i = 0; i < all.length; i++) {
            if (all[i].getName().equals(name)){
                return all[i];
            }
        }
        return null;
    }

    @Override
    public boolean contains(int id) {
        Author[] all = getAll();
        for (Author author : all) {
            if (author.getId() == id){
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean contains(String name) {
        Author[] all = getAll();
        for (Author author : all) {
            if (author.getName().equals(name)){
                return true;
            }
        }
        return false;
    }
}
