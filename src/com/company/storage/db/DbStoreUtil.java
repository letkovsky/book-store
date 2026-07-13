package com.company.storage.db;

import com.company.entity.Address;
import com.company.entity.Store;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DbStoreUtil {

    private static final String url = "jdbc:postgresql://localhost:5432/postgres";
    private static final String userConnect = "postgres";
    private static final String passwordConnect = "password";

    public static List<Store> getAll(){
        List<Store> list = new ArrayList<>();
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "select * from stores s join addresses a on s.address_id = a.id ");
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Address address = new Address(
                        resultSet.getInt(4),
                        resultSet.getString(5),
                        resultSet.getInt(6));
                Store store = new Store(
                        resultSet.getInt(1),
                        resultSet.getString(2),
                        address);
                list.add(store);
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
