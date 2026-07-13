package com.company.storage.db;

import com.company.entity.Author;
import com.company.entity.Book;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DbBookUtil {

    private static final String url = "jdbc:postgresql://localhost:5432/postgres";
    private static final String userConnect = "postgres";
    private static final String passwordConnect = "password";

    public static List<Book> getAll(){
        List<Book> list = new ArrayList<>();
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement("select * from books b join authors a on b.author_id = a.id");
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                Author author = new Author(
                        resultSet.getInt(6),
                        resultSet.getString(7),
                        resultSet.getString(8));
                Book book = new Book(
                        resultSet.getInt(1),
                        resultSet.getString(2),
                        resultSet.getString(3),
                        author,
                        resultSet.getInt(4));
                list.add(book);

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
