package com.company.service;

import com.company.entity.Address;
import com.company.entity.Author;
import com.company.entity.Book;

import java.util.Arrays;

public class TestService {
    public static void main(String[] args) {
        BookService bookService = new BookServiceImpl();
        AuthorService authorService = new AuthorServiceImpl();
        AddressService addressService = new AddressServiceImpl();
        addressService.save(new Address("pobeda",30));
        addressService.save(new Address("pravda",30));
        addressService.save(new Address("pobeda",40));
        System.out.println(Arrays.toString(addressService.getAllByStreet("pobeda")));


        Address[] address = addressService.getAll();
        for (int i = 0; i < address.length; i++) {
            System.out.println(address[i]);
        }



    }
}
