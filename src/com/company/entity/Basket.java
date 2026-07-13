package com.company.entity;

import java.util.Arrays;

public class Basket {
    private Book[] books = new Book[10];
    private int size = 0;

    public void add(Book book){
        books[size++] = book;
    }

    public boolean isEmpty(){
        return size == 0;
    }

    public boolean isFull(){
        return books.length == size;
    }

    public Book[] getAll(){
        int size = 0;
        for (int i = 0; i < books.length; i++) {
            if (books[i] != null) {
                size++;
            }
        }
         return Arrays.copyOf(this.books, size);
    }

    public void remove(Book book){
        for (int i = 0; i < books.length; i++) {
            if (books[i].equals(book)){
                for (int j = i; j < books.length; j++) {
                    books[j] = books[j + 1];
                }
                break;
            }
        }
    }
}
