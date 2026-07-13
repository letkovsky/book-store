package com.company.storage.db;

import com.company.entity.Role;
import com.company.entity.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DbUsersUtil {
    private final static String url = "jdbc:postgresql://localhost:5432/postgres";
    private final static String userConnect = "postgres";
    private final static String passwordConnect = "password";

    public static List<User> getAll(){
        Connection connection = null;
        List<User> list = new ArrayList<>();
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement("select * from users");
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                User user = new User(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getString("login"),
                        resultSet.getString("password"),
                        Role.valueOf(resultSet.getString("role")));
                list.add(user);
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        } finally {
            try {
                connection.close();
            } catch (SQLException throwables) {
                throwables.printStackTrace();
            }
        }
        return list;
    }
}
