package com.company.storage.file;

import com.company.entity.Role;
import com.company.entity.User;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class UserUtil {

    private static final String ROLES_PATH_UTIL = "roles.txt";
    private static final String SPLIT_REGEX_UTIL = " ";
    private static final String USERS_PATH_UTIL = "users.txt";
    private static final String PATTERN_UTIL = "%d %s %s %s %d \n";

    public static List<User> getAll(){
        List<User> all = new ArrayList<>();
        List<Role> allRole = new ArrayList<>();
        BufferedReader bufferedReader = null;
        BufferedReader bufferedReader1 = null;
        try {
            bufferedReader1 = new BufferedReader(new FileReader(ROLES_PATH_UTIL));
            String lineRole;
            while ((lineRole = bufferedReader1.readLine()) != null) {
                String[] s = lineRole.split(SPLIT_REGEX_UTIL);
                Role roleTemp = Role.valueOf(s[1]);
                allRole.add(roleTemp);
            }
            bufferedReader = new BufferedReader(new FileReader(USERS_PATH_UTIL));
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                String[] s1 = line.split(SPLIT_REGEX_UTIL);
                Role role = null;
                for (int i = 0; i < allRole.size(); i++) {
                    if (i + 1 == Integer.parseInt(s1[4])) {
                        role = allRole.get(i);
                    }
                }
                User user = new User(Integer.parseInt(s1[0]), s1[1], s1[2], s1[3], role);
                all.add(user);
            }
        } catch (IOException e) {

        } finally {
            try {
                bufferedReader.close();
                bufferedReader1.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return all;
    }
    protected static void writeFile(User[] allUsers){
        FileWriter fileWriter = null;
        BufferedReader bufferedReader = null;
        try {
            fileWriter = new FileWriter(USERS_PATH_UTIL);
            for (User user : allUsers) {
                bufferedReader = new BufferedReader(new FileReader(ROLES_PATH_UTIL));
                String lineRole;
                int roleId = 0;
                while ((lineRole = bufferedReader.readLine()) != null) {
                    String[] s1 = lineRole.split(SPLIT_REGEX_UTIL);
                    if (s1[1].equals(user.getRole().name())) {
                        roleId = Integer.parseInt(s1[0]);
                    }
                }
                String format = String.format(PATTERN_UTIL, user.getId(), user.getName(), user.getLogin(), user.getPassword(), roleId);
                fileWriter.write(format);

            }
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
}
