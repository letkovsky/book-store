package com.company.console.action;

import com.company.entity.Author;
import com.company.entity.Book;

public interface BookAction {
    void save();

    void deleteById();

    void deleteByTitle();

    void updateTitle();

    void updateDescription();

    void updateAuthor();

    void updatePrice();

    void getAll();

    void getById();

    void getByTitle();

    void getAllByPrice();

    void getAllByAuthor();
}
