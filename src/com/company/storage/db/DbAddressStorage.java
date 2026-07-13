package com.company.storage.db;

import com.company.entity.Address;
import com.company.storage.AddressStorage;

import java.sql.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DbAddressStorage implements AddressStorage {
    private final String url = "jdbc:postgresql://localhost:5432/postgres";
    private final String user = "postgres";
    private final String password = "password";


    @Override
    public void save(Address address) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, user, password);
            PreparedStatement preparedStatement = connection.prepareStatement("insert into addresses values (default ,?, ?)");
            preparedStatement.setString(1, address.getStreet());
            preparedStatement.setInt(2, address.getHome());
            preparedStatement.execute();
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        } finally {
            try {
                connection.close();
            } catch (SQLException throwables) {
                throwables.printStackTrace();
            }
        }
    }

    @Override
    public void update(int id, String newStreet) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, user, password);

            connection.setAutoCommit(false);

            PreparedStatement preparedStatement = connection.prepareStatement("UPDATE addresses SET street = ? where id = ?");
            preparedStatement.setString(1, newStreet);
            preparedStatement.setInt(2, id);
            preparedStatement.execute();

            PreparedStatement preparedStatementCheck = connection.prepareStatement("select * from addresses where id = ? AND street = ?");
            preparedStatementCheck.setInt(1, id);
            preparedStatementCheck.setString(2, newStreet);
            ResultSet resultSet = preparedStatementCheck.executeQuery();
            boolean next = resultSet.next();

            if (next) {
                connection.commit();
            } else {
                connection.rollback();
            }

        } catch (SQLException throwables) {
            throwables.printStackTrace();
        } finally {
            try {
                connection.setAutoCommit(true);
                connection.close();
            } catch (SQLException throwables) {
                throwables.printStackTrace();
            }
        }

    }

    @Override
    public void update(int id, int newHome) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, user, password);
            connection.setAutoCommit(false);
            PreparedStatement preparedStatement = connection.prepareStatement("UPDATE addresses SET home = ? where id = ?");
            preparedStatement.setInt(1, newHome);
            preparedStatement.setInt(2, id);
            preparedStatement.execute();

            PreparedStatement preparedStatementCheck = connection.prepareStatement("select * from addresses where id = ?");
            preparedStatementCheck.setInt(1, id);
            ResultSet resultSet = preparedStatementCheck.executeQuery();
            resultSet.next();
            int anInt = resultSet.getInt(3);
            if (anInt == newHome){
                connection.commit();
            }else {
                connection.rollback();
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
            try {
                connection.rollback();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } finally {
            try {
                connection.setAutoCommit(true);
                connection.close();
            } catch (SQLException throwables) {
                throwables.printStackTrace();
            }
        }

    }

    @Override
    public void delete(int id) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, user, password);
            connection.setAutoCommit(false);
            PreparedStatement preparedStatement = connection.prepareStatement("delete from addresses where id = ?");
            preparedStatement.setInt(1, id);
            preparedStatement.execute();

            if (!contains(id)) {
                connection.commit();
            } else {
                connection.rollback();
            }

        } catch (SQLException throwables) {
            throwables.printStackTrace();
        } finally {
            try {
                connection.setAutoCommit(true);
                connection.close();
            } catch (SQLException throwables) {
                throwables.printStackTrace();
            }
        }
    }

    @Override
    public void delete(Address address) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, user, password);
            connection.setAutoCommit(false);

            PreparedStatement preparedStatement = connection.prepareStatement("delete from addresses where street = ? AND home = ?");
            preparedStatement.setString(1, address.getStreet());  // delete by street and home,   id???
            preparedStatement.setInt(2, address.getHome());
            preparedStatement.execute();
            if (!contains(address)) {
                connection.commit();
            } else {
                connection.rollback();
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        } finally {
            try {
                connection.setAutoCommit(true);
                connection.close();
            } catch (SQLException throwables) {
                throwables.printStackTrace();
            }
        }

    }

    @Override
    public Address[] getAll() {
        return DbAddressUtil.getAll().toArray(new Address[0]);
    }

    @Override
    public Address[] getAllByHome(int home) {
        List<Address> list = new ArrayList<>();
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, user, password);
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM addresses where home = ?");
            preparedStatement.setInt(1, home);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Address address = new Address(resultSet.getInt("id"), resultSet.getString("street"), resultSet.getInt("home"));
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
        return list.toArray(new Address[0]);
    }

    @Override
    public Address[] getAllByStreet(String street) {
        List<Address> list = new ArrayList<>();
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, user, password);
            PreparedStatement preparedStatement = connection.prepareStatement("select * from addresses where street = ?");
            preparedStatement.setString(1, street);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Address address = new Address(resultSet.getInt("id"), resultSet.getString("street"), resultSet.getInt("home"));
                list.add(address);
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        } finally {
            try {
                connection.close();
            } catch (SQLException throwables) {
            }
        }
        return list.toArray(new Address[0]);
    }

    @Override
    public Address getById(int id) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, user, password);
            PreparedStatement preparedStatement = connection.prepareStatement("select * from addresses where id = ?");
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Address address = new Address(resultSet.getInt("id"), resultSet.getString("street"), resultSet.getInt("home"));
                return address;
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
        return null;
    }

    @Override
    public boolean contains(int id) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, user, password);
            PreparedStatement preparedStatement = connection.prepareStatement("select * from addresses where id = ?");
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                return true;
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
        return false;
    }

    @Override
    public boolean contains(Address address) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, user, password);
            PreparedStatement preparedStatement = connection.prepareStatement("select * from addresses where street = ? AND home = ?");
            preparedStatement.setString(1, address.getStreet());
            preparedStatement.setInt(2, address.getHome());
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                return true;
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
        return false;
    }
}
