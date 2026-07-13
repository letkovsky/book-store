package com.company.storage.inmemory;

import com.company.entity.Author;
import com.company.storage.AuthorStorage;

public class InMemoryAuthorStorage implements AuthorStorage {
    private static Author[] authors = new Author[10];
    private int size;

    @Override
    public void save(Author author) {
        for (int i = 0; i < authors.length; i++) {
            if (authors[i] == null){
                author.setId(++size);
                authors[i]= author;
                break;
            }
        }
    }

    @Override
    public void updateName(int id, String name) {
        for (int i = 0; i < authors.length; i++) {
            if (authors[i] == null)break;
            if (authors[i].getId() == id){
                authors[i].setName(name);
                break;
            }
        }

    }

    @Override
    public void updateDescription(int id, String description) {
        for (int i = 0; i < authors.length; i++) {
            if (authors[i] == null)break;
            if (authors[i].getId() == id){
                authors[i].setDescription(description);
            }
        }
    }

    @Override
    public void delete(int id) {
        int index = 0;
        for (int i = 0; i < authors.length - 1; i++) {
            if (authors[i] == null)break;
            index = i;
            if (authors[i].getId() == id){
                authors[i] = authors[i+1];
            }
        }
         authors[index] = null;

    }

    @Override
    public void delete(String name) {
        int index = 0;
        for (int i = 0; i < authors.length - 1; i++) {
            if (authors[i] == null)break;
            index = i;
            if (authors[i].getName().equals(name)){
                authors[i] = authors[i+1];
            }
        }
        authors[index] = null;
    }

    @Override
    public Author[] getAll() {
        int sizeOfAuthor = 0;
        for (int i = 0; i < authors.length; i++) {
            if (authors[i] == null)break;
            if (authors[i] != null){
            sizeOfAuthor++;
            }
        }

        Author[] newAuthors = new Author[sizeOfAuthor];

        for (int j = 0; j < newAuthors.length; j++) {

            newAuthors[j]=authors[j];
        }
        return newAuthors;
    }

    @Override
    public Author getById(int id) {

        for (int i = 0; i < authors.length; i++) {
            if (authors[i] == null)break;
            if (authors[i].getId() == id){
                return authors[i];
            }
        }
        return null;
    }

    @Override
    public Author getByName(String name) {
        for (int i = 0; i < authors.length; i++) {
            if (authors[i] == null)break;
            if (authors[i].getName().equals(name)){
                return authors[i];
            }
        }
        return null;
    }

    @Override
    public boolean contains(int id) {
        for (int i = 0; i < authors.length; i++) {
            if (authors[i] == null)break;
            if (authors[i].getId() == id){
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean contains(String name) {
        for (int i = 0; i < authors.length; i++) {
            if (authors[i] == null)break;
            if (authors[i].getName().equals(name)){
                return  true;
            }
        }
        return false;
    }
}
