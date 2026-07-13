package com.company.storage.db;

import com.company.entity.Address;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DbAddressUtil {

    private final static String url = "jdbc:postgresql://localhost:5432/postgres";
    private final static String user = "postgres";
    private final static String password = "password";


    public static List<Address> getAll() {
        List<Address> list = new ArrayList<>();
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, user, password);
            PreparedStatement preparedStatement = connection.prepareStatement("select * from addresses");
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Address address = new Address(
                        resultSet.getInt("id"),
                        resultSet.getString("street"),
                        resultSet.getInt("home"));
                list.add(address);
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
