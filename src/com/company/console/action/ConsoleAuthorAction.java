package com.company.console.action;

import com.company.console.util.ConsoleReader;
import com.company.console.util.ConsoleWriter;
import com.company.console.vlidator.AuthorValidator;
import com.company.entity.Author;
import com.company.service.AuthorService;
import com.company.service.AuthorServiceImpl;

import static com.company.console.util.ConsoleReader.*;
import static com.company.console.util.ConsoleWriter.writeString;

public class ConsoleAuthorAction implements AuthorAction {

    private AuthorService authorService = new AuthorServiceImpl();

    @Override
    public void save() {
        writeString("Enter name");
        String name = readString();
        if (!AuthorValidator.validName(name)){
            writeString(" Invalid name ");
            return;
        }
        writeString("Enter description");
        String description = readString();
        if (!AuthorValidator.validDescription(description)){
            writeString(" Invalid description ");
            return;
        }
        authorService.save(new Author(name, description));

    }

    @Override
    public void updateName() {
        writeString("Choose author");
        Author[] all = authorService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Author: " + all[i].getName());
        }
        int i = readInt() - 1;
        Author author = all[i];
        writeString("Enter new name");
        String newName = readString();
        if (!AuthorValidator.validName(newName)){
            writeString(" Invalid name ");
            return;
        }
        authorService.updateName(author.getId(), newName);
    }

    @Override
    public void updateDescription() {
        writeString("Choose author");
        Author[] authors = authorService.getAll();
        for (int i = 0; i < authors.length; i++) {
            writeString((i + 1) + " Description" + authors[i].getDescription());
        }
        int i = readInt() - 1;
        Author author = authors[i];
        writeString("Enter the new description");
        String newDescription = readString();
        if (!AuthorValidator.validDescription(newDescription)){
            writeString(" Invalid description ");
            return;
        }
        authorService.updateDescription(author.getId(), newDescription);

    }

    @Override
    public void deleteById() {
        writeString("Choose author");
        Author[] authors = authorService.getAll();
        for (int i = 0; i < authors.length; i++) {
            writeString((i + 1) + " Author " + authors[i].getName());
        }
        int i = readInt() - 1;
        Author author = authors[i];
        authorService.delete(author.getId());
    }

    @Override
    public void deleteByName() {
        writeString("Enter name");
        String name = readString();
        if (!AuthorValidator.validName(name)){
            writeString(" Invalid name ");
            return;
        }
        authorService.getByName(name);
    }

    @Override
    public void getAll() {
        Author[] all = authorService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Author: " + all[i].getName() + ", Description: " + all[i].getDescription());
        }
    }

    @Override
    public void getById() {
        writeString("Choose author");
        Author[] authors = authorService.getAll();
        for (int i = 0; i < authors.length; i++) {
            writeString((i + 1) + " Description " + authors[i].getDescription());
        }
        int i = readInt() - 1;
        Author author = authors[i];
        Author byId = authorService.getById(author.getId());
        writeString("Author: " + byId.getName() + ", Description: " + byId.getDescription());
    }

    @Override
    public void getByName() {
        writeString(" Enter the name ");
        String name = readString();
        if (!AuthorValidator.validName(name)){
            writeString(" Invalid name ");
            return;
        }
        Author byName = authorService.getByName(name);
        writeString("Author: " + byName.getName() + ", Description: " + byName.getDescription());
    }
}
