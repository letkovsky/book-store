package com.company.console.action;

import com.company.console.ConsoleApplication;
import com.company.console.vlidator.UserValidator;
import com.company.entity.Basket;
import com.company.entity.Role;
import com.company.entity.Session;
import com.company.entity.User;
import com.company.service.UserService;
import com.company.service.UserServiceImpl;

import static com.company.console.util.ConsoleReader.readInt;
import static com.company.console.util.ConsoleReader.readString;
import static com.company.console.util.ConsoleWriter.writeString;

public class ConsoleUserAction implements UserAction {

    private UserService userService = new UserServiceImpl();

    @Override
    public void save() {
        writeString("Hello, enter name");
        String name = readString();
        if (!UserValidator.validName(name)) {
            writeString(" Invalid name ");
            return;
        }
        writeString("Enter login");
        String login = readString();
        if (!UserValidator.validLogin(login)) {
            writeString(" Invalid login ");
            return;
        }
        writeString("Enter password");
        String password = readString();
        if (!UserValidator.validPassword(password)) {
            writeString(" Invalid password ");
            return;
        }
        userService.save(new User(name, login, password, Role.ADMIN));
    }

    @Override
    public void registration() {
        writeString("Hello, enter name");
        String name = readString();
        if (!UserValidator.validName(name)) {
            writeString(" Invalid name ");
            return;
        }
        writeString("Enter login");
        String login = readString();
        if (!UserValidator.validLogin(login)) {
            writeString(" Invalid login ");
            return;
        }
        writeString("Enter password");
        String password = readString();
        if (!UserValidator.validPassword(password)) {
            writeString(" Invalid password ");
            return;
        }
        userService.save(new User(name, login, password, Role.USER));
    }

    @Override
    public void authorization() {
        writeString("Enter login");
        String login = readString();
        if (!UserValidator.validLogin(login)) {
            writeString(" Invalid login ");
            return;
        }
        writeString("Enter password");
        String password = readString();
        if (!UserValidator.validPassword(password)) {
            writeString(" Invalid password ");
            return;
        }

        User byLogin = userService.getByLogin(login);
        if (byLogin != null){
            if (byLogin.getPassword().equals(password)){
                ConsoleApplication.session = new Session(byLogin, new Basket());
            } else {
                writeString(" Wrong password! ");
            }
        } else {
            writeString(" User not found! ");
        }
    }

    @Override
    public void logout() {
        ConsoleApplication.session = null;
    }

    @Override
    public void deleteById() {
        writeString(" Choose user ");
        User[] all = userService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Name: " + all[i].getName() + " Login: " + all[i].getLogin());
        }
        int i = readInt() - 1;
        User user = all[i];
        int id = user.getId();
        userService.deleteById(id);
    }

    @Override
    public void deleteByLogin() {
        writeString(" Enter login ");
        String login = readString();
        if (!UserValidator.validLogin(login)) {
            writeString(" Invalid login ");
            return;
        }
        userService.deleteByLogin(login);
    }

    @Override
    public void updatePassword() {
        writeString(" Choose user ");
        User[] all = userService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Name: " + all[i].getName() + " Login: " + all[i].getLogin());
        }
        int i = readInt() - 1;
        User user = all[i];
        int id = user.getId();
        writeString(" Enter new password");
        String password = readString();
        if (!UserValidator.validPassword(password)) {
            writeString(" Invalid password ");
            return;
        }
        userService.updatePassword(id, password);

    }

    @Override
    public void updatePasswordByUser() {
        writeString(" Enter new password");
        String password = readString();
        if (!UserValidator.validPassword(password)) {
            writeString(" Invalid password ");
            return;
        }
        userService.updatePassword(ConsoleApplication.session.getUser().getId(), password);
    }

    @Override
    public void updateName() {
        writeString(" Choose user ");
        User[] all = userService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Name: " + all[i].getName() + " Login: " + all[i].getLogin());
        }
        int i = readInt() - 1;
        User user = all[i];
        int id = user.getId();
        writeString(" Enter new name");
        String name = readString();
        if (!UserValidator.validName(name)) {
            writeString(" Invalid name ");
            return;
        }
        userService.updateName(id, name);
    }

    @Override
    public void updateNameByUser() {
        writeString(" Enter new name");
        String name = readString();
        if (!UserValidator.validName(name)) {
            writeString(" Invalid name ");
            return;
        }
        userService.updateName(ConsoleApplication.session.getUser().getId(), name);
    }

    @Override
    public void updateLogin() {
        writeString(" Choose user ");
        User[] all = userService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Name: " + all[i].getName() + " Login: " + all[i].getLogin());
        }
        int i = readInt() - 1;
        User user = all[i];
        int id = user.getId();
        writeString(" Enter new login");
        String login = readString();
        if (!UserValidator.validLogin(login)) {
            writeString(" Invalid login ");
            return;
        }
        userService.updateLogin(id, login);
    }


    @Override
    public void getAll() {
        User[] all = userService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Name: " + all[i].getName() + " Login: " + all[i].getLogin());
        }
    }

    @Override
    public void getAllByName() {
        writeString(" Enter name ");
        String name = readString();
        if (!UserValidator.validName(name)) {
            writeString(" Invalid name ");
            return;
        }
        User[] allByName = userService.getAllByName(name);
        for (int i = 0; i < allByName.length; i++) {
            writeString((i + 1) + " Name: " + allByName[i].getName() + " Login: " + allByName[i].getLogin());
        }
    }

    @Override
    public void getById() {
        writeString(" Choose user ");
        User[] all = userService.getAll();
        for (int i = 0; i < all.length; i++) {
            writeString((i + 1) + " Name: " + all[i].getName() + " Login: " + all[i].getLogin());
        }
        int i = readInt() - 1;
        User user = all[i];
        int id = user.getId();
        User byId = userService.getById(id);
        writeString(" Name: " + byId.getName() + " Login: " + byId.getLogin());
    }

    @Override
    public void getByLogin() {
        writeString(" Enter login ");
        String login = readString();
        if (!UserValidator.validLogin(login)) {
            writeString(" Invalid login ");
            return;
        }
        User byLogin = userService.getByLogin(login);
        writeString(" Name: " + byLogin.getName() + " Login: " + byLogin.getLogin());
    }
}
