package com.company.storage.db;

import com.company.entity.Author;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DbAuthorsUtil {
    private final static String url = "jdbc:postgresql://localhost:5432/postgres";
    private final static String userConnect = "postgres";
    private final static String passwordConnect = "password";


    public static List<Author> getAll(){
        List<Author> list = new ArrayList<>();
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement("select * from authors");
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Author author = new Author(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getString("description"));
                list.add(author);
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
