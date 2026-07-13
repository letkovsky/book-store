package com.company.storage.file;

import com.company.entity.Role;
import com.company.entity.User;
import com.company.storage.UserStorage;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FileUserStorage implements UserStorage {

    private final String ROLES_PATH = "roles.txt";
    private final String SPLIT_REGEX = " ";
    private final String USERS_PATH = "users.txt";
    private final String PATTERN = "%d %s %s %s %d \n";

    public static void main(String[] args) {
        FileUserStorage fileUserStorage = new FileUserStorage();
        User user = new User("test3", "test3", "test3", Role.ADMIN);
//        fileUserStorage.save(user);
        System.out.println(Arrays.toString(fileUserStorage.getAll()));
        fileUserStorage.deleteByLogin("test2");


    }

    @Override
    public void save(User user) {
        FileWriter fileWriter = null;
        BufferedReader bufferedReader = null;
        try {
            int id = 0;
            bufferedReader = new BufferedReader(new FileReader(ROLES_PATH));
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                String[] s = line.split(SPLIT_REGEX);
                Role role = user.getRole();
                if (s[1].equals(role.name())) {
                    id = Integer.parseInt(s[0]);
                }
            }
            fileWriter = new FileWriter(USERS_PATH, true);
            String format = String.format(PATTERN, incId(), user.getName(), user.getLogin(), user.getPassword(), id);
            fileWriter.write(format);
        } catch (IOException e) {

        } finally {
            try {
                fileWriter.close();
                bufferedReader.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private int incId() {
        List<User> all = UserUtil.getAll();
        if (all.size() == 0) return 1;
        return all.get(all.size() - 1).getId() + 1;
    }

    @Override
    public void deleteById(int id) {
        User[] all = getAll();
        ArrayList<User> allUsers = new ArrayList<>(Arrays.asList(all));
        for (User user : allUsers) {
            if (user.getId() == id) {
                allUsers.remove(user);
                break;
            }
        }
        UserUtil.writeFile(allUsers.toArray(new User[0]));
    }

    @Override
    public void deleteByLogin(String login) {
        User[] all = getAll();
        ArrayList<User> allUsers = new ArrayList<>(Arrays.asList(all));
        for (User user : allUsers) {
            if (user.getLogin().equals(login)) {
                allUsers.remove(user);
                break;
            }
        }
        UserUtil.writeFile(allUsers.toArray(new User[0]));
    }

    @Override
    public void updatePassword(int id, String password) {
        User[] all = getAll();
        ArrayList<User> allUsers = new ArrayList<>(Arrays.asList(all));
        for (User user : allUsers) {
            if (user.getId() == id) {
                user.setPassword(password);
                break;
            }
        }
        UserUtil.writeFile(allUsers.toArray(new User[0]));
    }

    @Override
    public void updateName(int id, String name) {
        User[] all = getAll();
        ArrayList<User> allUsers = new ArrayList<>(Arrays.asList(all));
        for (User user : allUsers) {
            if (user.getId() == id) {
                user.setName(name);
                break;
            }
        }
        UserUtil.writeFile(allUsers.toArray(new User[0]));
    }

    @Override
    public void updateLogin(int id, String login) {
        User[] all = getAll();
        ArrayList<User> allUsers = new ArrayList<>(Arrays.asList(all));
        for (User user : allUsers) {
            if (user.getId() == id) {
                user.setLogin(login);
                break;
            }
        }
        UserUtil.writeFile(allUsers.toArray(new User[0]));
    }

    @Override
    public User[] getAll() {
        return UserUtil.getAll().toArray(new User[0]);
    }

    @Override
    public User[] getAllByName(String name) {
        User[] all = getAll();
        ArrayList<User> usersByName = new ArrayList<>();
        for (User user : all) {
            if (user.getName().equals(name)) {
                usersByName.add(user);
            }
        }
        return usersByName.toArray(new User[0]);
    }

    @Override
    public User getById(int id) {
        User[] all = getAll();
        for (User user : all) {
            if (user.getId() == id) return user;
        }
        return null;
    }

    @Override
    public User getByLogin(String login) {
        User[] all = getAll();
        for (User user : all) {
            if (user.getLogin().equals(login)) return user;
        }
        return null;
    }

    @Override
    public boolean contains(String login) {
        User[] all = getAll();
        for (User user : all) {
            if (user.getLogin().equals(login)) return true;
        }
        return false;
    }

    @Override
    public boolean contains(int id) {
        User[] all = getAll();
        for (User user : all) {
            if (user.getId() == id) return true;
        }
        return false;
    }

//    ArrayList<User> all = new ArrayList<>();
//    BufferedReader bufferedReader = null;
//    BufferedReader bufferedReader1 = null;
//        try {
//        bufferedReader = new BufferedReader(new FileReader("users.txt"));
//        String line;
//        while ((line = bufferedReader.readLine()) != null) {
//            String[] s = line.split(" ");
//            bufferedReader1 = new BufferedReader(new FileReader("roles.txt"));
//            String lineRole;
//            Role role = null;
//            while ((lineRole = bufferedReader1.readLine()) != null) {
//                String[] s1 = lineRole.split(" ");
//                if (Integer.parseInt(s1[0]) == Integer.parseInt(s[4])) {
//                    String s2 = s1[1];
//                    role = Role.valueOf(s2);
//                }
//            }
//            User user = new User(Integer.parseInt(s[0]), s[1], s[2], s[3], role);
//            all.add(user);
//        }
//    } catch (IOException e) {
//
//    } finally {
//        try {
//            bufferedReader.close();
//            bufferedReader1.close();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }
//        return all.toArray(new User[0]);

}
