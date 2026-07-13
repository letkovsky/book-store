package com.company.console.action;

import com.company.console.vlidator.AddressValidator;
import com.company.entity.Address;
import com.company.service.AddressService;
import com.company.service.AddressServiceImpl;

import static com.company.console.util.ConsoleReader.readInt;
import static com.company.console.util.ConsoleReader.readString;
import static com.company.console.util.ConsoleWriter.writeString;

public class ConsoleAddressAction implements AddressAction {

    private AddressService addressService = new AddressServiceImpl();

    @Override
    public void save() {
        writeString(" Enter new street ");
        String street = readString();
        if (!AddressValidator.validStreet(street)) {
            writeString("Invalid street!");
            return;
        }
        writeString(" Enter new home ");
        int home = readInt();
        if (!AddressValidator.validHome(home)){
            writeString("Invalid home!");
            return;
        }
        addressService.save(new Address(street, home));
    }

    @Override
    public void updateByNewStreet() {
        writeString(" Choose address ");
        Address[] all = addressService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Street : " + all[i].getStreet() + " Home : " + all[i].getHome());
        }
        int i = readInt() - 1;
        Address address = all[i];
        int id = address.getId();
        writeString(" Enter new street ");
        String newStreet = readString();
        if (!AddressValidator.validStreet(newStreet)){
            writeString(" Invalid street ");
            return;
        }
        addressService.update(id, newStreet);
    }

    @Override
    public void updateByNewHome() {
        writeString(" Choose address ");
        Address[] all = addressService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Street : " + all[i].getStreet() + " Home : " + all[i].getHome());
        }
        int i = readInt() - 1;
        Address address = all[i];
        int id = address.getId();
        writeString(" Enter new home ");
        int newHome = readInt();
        if (!AddressValidator.validHome(newHome)){
            writeString(" Invalid home ");
            return;
        }
        addressService.update(id, newHome);
    }

    @Override
    public void deleteById() {
        writeString(" Choose address ");
        Address[] all = addressService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Street : " + all[i].getStreet() + " Home : " + all[i].getHome());
        }
        int i = readInt() - 1;
        if (i < 0){
            writeString(" Invalid input ");
            return;
        }
        Address address = all[i];
        int id = address.getId();
        addressService.delete(id);
    }

    @Override
    public void deleteByAddress() {
        writeString(" Enter street ");
        String street = readString();
        if (!AddressValidator.validStreet(street)){
            writeString(" Invalid street ");
            return;
        }
        writeString(" Enter home ");
        int home = readInt();
        if (!AddressValidator.validHome(home)){
            writeString(" Invalid home ");
            return;
        }
        addressService.delete(new Address(street,home));
    }

    @Override
    public void getAll() {
        Address[] all = addressService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Street : " + all[i].getStreet() + " Home : " + all[i].getHome());
        }
    }

    @Override
    public void getAllByHome() {
        writeString(" Enter home ");
        int home = readInt();
        if (!AddressValidator.validHome(home)){
            writeString(" Invalid street ");
            return;
        }
        Address[] allByHome = addressService.getAllByHome(home);
        for (int i = 0; i < allByHome.length; i++) {
            writeString((i + 1) + " Street : " + allByHome[i].getStreet() + " Home : " + allByHome[i].getHome());
        }
    }

    @Override
    public void getAllByStreet() {
        writeString(" Enter street ");
        String street = readString();
        if (!AddressValidator.validStreet(street)){
            writeString(" Invalid street ");
            return;
        }
        Address[] allByStreet = addressService.getAllByStreet(street);
        for (int i = 0; i < allByStreet.length; i++) {
            writeString((i + 1) + " Street : " + allByStreet[i].getStreet() + " Home : " + allByStreet[i].getHome());
        }
    }

    @Override
    public void getById() {
        Address[] all = addressService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Street : " + all[i].getStreet() + " Home : " + all[i].getHome());
        }
        int i = readInt() - 1;
        Address address = all[i];
        int id = address.getId();
        Address byId = addressService.getById(id);
        writeString(" Street : " + byId.getStreet() + " Home : " + byId.getHome());
    }
}
