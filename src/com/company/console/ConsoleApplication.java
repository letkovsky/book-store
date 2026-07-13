package com.company.console;

import com.company.console.action.*;
import com.company.entity.Basket;
import com.company.entity.Book;
import com.company.entity.Role;
import com.company.entity.Session;


import static com.company.console.util.ConsoleReader.readInt;
import static com.company.console.util.ConsoleReader.readString;
import static com.company.console.util.ConsoleWriter.writeString;


public class ConsoleApplication  {
    public static Session session = null;

    private UserAction userAction = new ConsoleUserAction();
    private BookAction bookAction = new ConsoleBookAction();
    private AuthorAction authorAction = new ConsoleAuthorAction();
    private AddressAction addressAction = new ConsoleAddressAction();
    private StoreAction storeAction = new ConsoleStoreAction();
    private OrderAction orderAction = new ConsoleOrderAction();

    public void run() {
        while (true){
            if (session == null){
                writeString("Hello guest!");
                guestMenu();
                switch (readInt()){
                    case 0:
                        return;
                    case 1:
                        userAction.registration();
                        break;
                    case 2:
                        userAction.authorization();
                        break;
                }
            } else if (session.getUser().getRole().equals(Role.USER)){
                writeString("Hello " + session.getUser().getName());
                userMenu();
                switch (readInt()){
                    case 0:
                        userAction.logout();
                        break;
                    case 1:
                        userBookMenu();
                        switch (readInt()){
                            case 0:
                                continue;
                            case 1:
                                bookAction.getByTitle();
                                break;
                            case 2:
                                bookAction.getAllByAuthor();
                                break;
                            case 3:
                                bookAction.getAllByPrice();
                                break;
                        }
                        break;
                    case 2:
                        accountMenu();
                        switch (readInt()){
                            case 0:
                                continue;
                            case 1:
                                userAction.updateNameByUser();
                                break;
                            case 2:
                                userAction.updatePasswordByUser();
                                break;
                        }
                        break;
                    case 3:
                        basketMenu();
                        switch (readInt()){
                            case 0:
                                continue;
                            case 1:
                                orderAction.save();
                                break;
                        }
                        break;
                    case 4:
                        userOrderMenu();
                        switch (readInt()){
                            case 0:
                                continue;
                            case 1:
                                orderAction.getAllByUserForUser();
                                break;
                        }
                        break;
                }
            } else if (session.getUser().getRole().equals(Role.ADMIN)){
                adminMenu();
                switch (readInt()){
                    case 0:
                        userAction.logout();
                        break;
                    case 1:
                        adminBookMenu();
                        switch (readInt()){
                            case 0:
                                continue;
                            case 1:
                                bookAction.save();
                                break;
                            case 2:
                                bookAction.deleteById();
                                break;
                            case 3:
                                bookAction.deleteByTitle();
                                break;
                            case 4:
                                bookAction.updateTitle();
                                break;
                            case 5:
                                bookAction.updateDescription();
                                break;
                            case 6:
                                bookAction.updateAuthor();
                                break;
                            case 7:
                                bookAction.updatePrice();
                                break;
                            case 8:
                                bookAction.getAll();
                                break;
                            case 9:
                                bookAction.getById();
                                break;
                            case 10:
                                bookAction.getByTitle();
                                break;
                            case 11:
                                bookAction.getAllByPrice();
                                break;
                            case 12:
                                bookAction.getAllByAuthor();
                                break;
                        }
                        break;
                    case 2:
                        authorMenu();
                        switch (readInt()){
                            case 0:
                                continue;
                            case 1:
                                authorAction.save();
                                break;
                            case 2:
                                authorAction.updateName();
                                break;
                            case 3:
                                authorAction.updateDescription();
                                break;
                            case 4:
                                authorAction.deleteById();
                                break;
                            case 5:
                                authorAction.deleteByName();
                                break;
                            case 6:
                                authorAction.getAll();
                                break;
                            case 7:
                                authorAction.getById();
                                break;
                            case 8:
                                authorAction.getByName();
                                break;
                        }
                       break;

                    case 3:
                        addressMenu();
                        switch (readInt()){
                            case 0:
                                continue;
                            case 1:
                                addressAction.save();
                                break;
                            case 2:
                                addressAction.updateByNewStreet();
                                break;
                            case 3:
                                addressAction.updateByNewHome();
                                break;
                            case 4:
                                addressAction.deleteById();
                                break;
                            case 5:
                                addressAction.deleteByAddress();
                                break;
                            case 6:
                                addressAction.getAll();
                                break;
                            case 7:
                                addressAction.getAllByHome();
                                break;
                            case 8:
                                addressAction.getAllByStreet();
                                break;
                            case 9:
                                addressAction.getById();
                                break;
                        }
                        break;
                    case 4:
                        storeMenu();
                        switch (readInt()){
                            case 0:
                                continue;
                            case 1:
                                storeAction.save();
                                break;
                            case 2:
                                storeAction.updateTitle();
                                break;
                            case 3:
                                storeAction.updateAddress();
                                break;
                            case 4:
                                storeAction.deleteById();
                                break;
                            case 5:
                                storeAction.deleteByTitle();
                                break;
                            case 6:
                                storeAction.getAll();
                                break;
                            case 7:
                                storeAction.getById();
                                break;
                            case 8:
                                storeAction.getByAddress();
                                break;
                            case 9:
                                storeAction.getByTitle();
                                break;
                        }
                        break;
                    case 5:
                        usersMenu();
                        switch (readInt()){
                            case 0:
                                continue;
                            case 1:
                            userAction.save();
                            break;
                            case 2:
                                userAction.registration();
                                break;
                            case 3:
                                userAction.authorization();
                                break;
                            case 4:
                                userAction.logout();
                            case 5:
                                userAction.deleteById();
                                break;
                            case 6:
                                userAction.deleteByLogin();
                                break;
                            case 7:
                                userAction.updatePassword();
                                break;
                            case 8:
                                userAction.updatePasswordByUser();
                                break;
                            case 9:
                                userAction.updateName();
                                break;
                            case 10:
                                userAction.updateNameByUser();
                                break;
                            case 11:
                                userAction.updateLogin();
                                break;
                            case 12:
                                userAction.getAll();
                                break;
                            case 13:
                                userAction.getAllByName();
                                break;
                            case 14:
                                userAction.getById();
                                break;
                            case 15:
                                userAction.getByLogin();
                                break;
                        }
                        break;
                    case 6:
                        orderMenu();
                        switch (readInt()){
                            case 0:
                                continue;
                            case 1:
                                orderAction.save();
                                break;
                            case 2:
                                orderAction.updateStatus();
                                break;
                            case 3:
                                orderAction.updateType();
                                break;
                            case 4:
                                orderAction.addBook();
                                break;
                            case 5:
                                orderAction.deleteBook();
                                break;
                            case 6:
                                orderAction.updateAddress();
                                break;
                            case 7:
                                orderAction.updateStore();
                                break;
                            case 8:
                                orderAction.deleteById();
                                break;
                            case 9:
                                orderAction.deleteByOrder();
                                break;
                            case 10:
                                orderAction.getAll();
                                break;
                            case 11:
                                orderAction.getAllByUser();
                                break;
                            case 12:
                                orderAction.getAllByUserForUser();
                                break;
                            case 13:
                                orderAction.getAllByAddress();
                                break;
                            case 14:
                                orderAction.getAllByStore();
                                break;
                            case 15:
                                orderAction.getAllByStatus();
                                break;
                            case 16:
                                orderAction.getAllByType();
                                break;
                            case 17:
                                orderAction.getById();
                                break;
                        }
                        break;

                }
            }
        }
    }

    private void basketMenu(){
        Book[] all = session.getBasket().getAll();
        for (Book book : all) {
            writeString("Book " + book.getTitle());
        }
        writeString("0 - Back");
        writeString("1 - Create order");
    }

    private void orderMenu() {
        writeString("0 - Back");
        writeString("1 - Save");
        writeString("2 - UpdateStatus");
        writeString("3 - UpdateType");
        writeString("4 - AddBook");
        writeString("5 - DeleteBook");
        writeString("6 - UpdateAddress");
        writeString("7 - UpdateStore");
        writeString("8 - DeleteById");
        writeString("9 - DeleteByOrder");
        writeString("10 - GetAll");
        writeString("11 - GetAllByUser");
        writeString("12 - GetAllByUserForUser");
        writeString("13 - GetAllByAddress");
        writeString("14 - GetAllByStore");
        writeString("15 - GetAllByStatus");
        writeString("16 - GetAllByType");
        writeString("17 - GetById");
    }

    private void usersMenu() {
        writeString("0 - Back");
        writeString("1 - Save");
        writeString("2 - Registration");
        writeString("3 - Authorization");
        writeString("4 - Logout");
        writeString("5 - DeleteById");
        writeString("6 - DeleteByLogin");
        writeString("7 - UpdatePassword");
        writeString("8 - UpdatePasswordByUser");
        writeString("9 - UpdateName");
        writeString("10 - UpdateNameByUser");
        writeString("11 - UpdateLogin");
        writeString("12 - GetAll");
        writeString("13 - GetAllByName");
        writeString("14 - GetById");
        writeString("15 - GetByLogin");
    }

    private void storeMenu() {
        writeString("0 - Back");
        writeString("1 - Save");
        writeString("2 - UpdateTitle");
        writeString("3 - UpdateAddress");
        writeString("4 - DeleteById");
        writeString("5 - DeleteByTitle");
        writeString("6 - GetAll");
        writeString("7 - GetById");
        writeString("8 - GetByAddress");
        writeString("9 - GetByTitle");
    }

    private void addressMenu() {
        writeString("0 - Back");
        writeString("1 - Save");
        writeString("2 - UpdateByNewStreet");
        writeString("3 - UpdateByNewHome");
        writeString("4 - DeleteById");
        writeString("5 - DeleteByAddress");
        writeString("6 - GetAll");
        writeString("7 - GetAllByHome");
        writeString("8 - GetAllByStreet");
        writeString("9 - GetById");
    }

    private void authorMenu() {
        writeString("0 - Back");
        writeString("1 - Save");
        writeString("2 - UpdateName");
        writeString("3 - UpdateDescription");
        writeString("4 - DeleteById");
        writeString("5 - DeleteByName");
        writeString("6 - GetAll");
        writeString("7 - GetById");
        writeString("8 - GetByName");
    }

    private void adminBookMenu() {
        writeString("0 - Back");
        writeString("1 - Save");
        writeString("2 - DeleteById");
        writeString("3 - DeleteByTitle");
        writeString("4 - UpdateTitle");
        writeString("5 - UpdateDescription");
        writeString("6 - UpdateAuthor");
        writeString("7 - UpdatePrice");
        writeString("8 - GetAll");
        writeString("9 - GetById");
        writeString("10 - GetByTitle");
        writeString("11 - GetAllByPrice");
        writeString("12 - GetAllByAuthor");
    }
    
    private void adminMenu() {
        writeString("0 - Logout");
        writeString("1 - Book menu");
        writeString("2 - Author menu");
        writeString("3 - Address menu");
        writeString("4 - Store menu");
        writeString("5 - Users menu");
        writeString("6 - Order menu");
    }

    private void accountMenu() {
        writeString("Info:");
        writeString("Name: " + session.getUser().getName());
        writeString("Login: " + session.getUser().getLogin());
        writeString("0 - Back");
        writeString("1 - Update name");
        writeString("2 - Update password");
    }

    private void userBookMenu() {
        writeString("0 - Back");
        writeString("1 - Find by title");
        writeString("2 - Find all by author");
        writeString("3 - Find all by price");
    }

    private void userMenu() {
        writeString("0 - Logout");
        writeString("1 - Book menu");
        writeString("2 - Account");
        writeString("3 - Basket");
        writeString("4 - Orders");
    }

    private void userOrderMenu(){
        writeString("0 - Back");
        writeString("1 - Find all");
    }

    private void guestMenu(){
        writeString("0 - Exit");
        writeString("1 - Registration");
        writeString("2 - Authorization");
    }
}
