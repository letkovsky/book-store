package com.company.console.action;

import com.company.console.vlidator.StoreValidator;
import com.company.entity.Address;
import com.company.entity.Store;
import com.company.service.AddressService;
import com.company.service.AddressServiceImpl;
import com.company.service.StoreService;
import com.company.service.StoreServiceImpl;

import static com.company.console.util.ConsoleReader.readInt;
import static com.company.console.util.ConsoleReader.readString;
import static com.company.console.util.ConsoleWriter.writeString;

public class ConsoleStoreAction implements StoreAction {

    private StoreService storeService = new StoreServiceImpl();
    private AddressService addressService = new AddressServiceImpl();

    @Override
    public void save() {
        writeString(" Choose address ");
        Address[] all = addressService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Street : " + all[i].getStreet() + " Home : " + all[i].getHome());
        }
        int i = readInt() - 1;
        Address address = all[i];
        writeString(" Enter new title ");
        String title = readString();
        if (!StoreValidator.validTitle(title)) {
            writeString(" Invalid title ");
            return;
        }
        storeService.save(new Store(title, address));
    }

    @Override
    public void updateTitle() {
        Store[] all = storeService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Title: " + all[i].getTitle() + " Address: " + all[i].getAddress());// тут не уверен адресс или расписать стри и хоум?
        }
        int i = readInt() - 1;
        Store store = all[i];
        int id = store.getId();
        writeString(" Enter new title ");
        String newTitle = readString();
        if (!StoreValidator.validTitle(newTitle)) {
            writeString(" Invalid title ");
            return;
        }
        storeService.updateTitle(id, newTitle);
    }

    @Override
    public void updateAddress() {
        Store[] all = storeService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Title: " + all[i].getTitle() + " Address: " + all[i].getAddress());// тут не уверен адресс или расписать стри и хоум?
        }
        int i = readInt() - 1;
        Store store = all[i];
        int id = store.getId();

        writeString(" Choose address ");
        Address[] all2 = addressService.getAll();
        for (int i2 = 0; i2 < all2.length; i2++) {
            writeString((i2 + 1) + " Street : " + all2[i2].getStreet() + " Home : " + all2[i2].getHome());
        }
        int i2 = readInt() - 1;
        Address address = all2[i2];

        storeService.updateAddress(id, address);

    }

    @Override
    public void deleteById() {
        writeString(" Choose store ");
        Store[] all = storeService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Title: " + all[i].getTitle() + " Address: " + all[i].getAddress());
        }
        int i = readInt() - 1;
        Store store = all[i];
        int id = store.getId();
        storeService.deleteById(id);

    }

    @Override
    public void deleteByTitle() {
        writeString(" Enter title ");
        String title = readString();
        if (!StoreValidator.validTitle(title)) {
            writeString(" Invalid title ");
            return;
        }
        storeService.deleteByTitle(title);
    }

    @Override
    public void getAll() {
        Store[] all = storeService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Title: " + all[i].getTitle() + " Address: " + all[i].getAddress());
        }

    }

    @Override
    public void getById() {
        writeString(" Choose store ");
        Store[] all = storeService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Title: " + all[i].getTitle() + " Address: " + all[i].getAddress());
        }
        int i = readInt() - 1;
        Store store = all[i];
        int id = store.getId();
        Store byId = storeService.getById(id);
        writeString(" Title: " + byId.getTitle() + " Address: " + byId.getAddress());
    }

    @Override
    public void getByAddress() {
        writeString(" Choose address ");
        Address[] all = addressService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Street : " + all[i].getStreet() + " Home : " + all[i].getHome());
        }
        int i = readInt() - 1;
        Address address = all[i];
        Store byAddress = storeService.getByAddress(address);
        writeString(" Title: " + byAddress.getTitle());

    }

    @Override
    public void getByTitle() {
        writeString(" Enter title ");
        String title = readString();
        if (!StoreValidator.validTitle(title)) {
            writeString(" Invalid title ");
            return;
        }
        Store byTitle = storeService.getByTitle(title);
        writeString(" Title: " + byTitle.getTitle());
    }
}
