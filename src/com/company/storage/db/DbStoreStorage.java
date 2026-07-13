package com.company.storage.db;

import com.company.entity.Address;
import com.company.entity.Store;
import com.company.storage.StoreStorage;

import java.sql.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DbStoreStorage implements StoreStorage {
    private final String url = "jdbc:postgresql://localhost:5432/postgres";
    private final String userConnect = "postgres";
    private final String passwordConnect = "password";


    @Override
    public void save(Store store) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement("insert into stores values (default , ?, ?)");
            preparedStatement.setString(1, store.getTitle());
            preparedStatement.setInt(2, store.getAddress().getId());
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
    public void updateTitle(int id, String title) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            connection.setAutoCommit(false);
            PreparedStatement preparedStatement = connection.prepareStatement("update stores set title = ? where id = ?");
            preparedStatement.setString(1, title);
            preparedStatement.setInt(2, id);
            preparedStatement.execute();

            PreparedStatement preparedStatementCheck = connection.prepareStatement("select * from stores where id = ? AND title = ?");
            preparedStatementCheck.setInt(1, id);
            preparedStatementCheck.setString(2, title);
            ResultSet resultSet = preparedStatementCheck.executeQuery();
            if (resultSet.next()) {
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
    public void updateAddress(int id, Address address) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            connection.setAutoCommit(false);
            PreparedStatement preparedStatement = connection.prepareStatement("update stores set address_id = ? where id = ?");
            preparedStatement.setInt(1, address.getId());
            preparedStatement.setInt(2, id);
            preparedStatement.execute();
            PreparedStatement preparedStatementCheck = connection.prepareStatement("select  * from stores where id = ? AND address_id = ?");
            preparedStatementCheck.setInt(1, id);
            preparedStatementCheck.setInt(2, address.getId());
            ResultSet resultSet = preparedStatementCheck.executeQuery();
            if (resultSet.next()) {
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
    public void deleteById(int id) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            connection.setAutoCommit(false);
            PreparedStatement preparedStatement = connection.prepareStatement("delete from stores where id = ?");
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
    public void deleteByTitle(String title) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            connection.setAutoCommit(false);
            PreparedStatement preparedStatement = connection.prepareStatement("delete from stores where title = ?");
            preparedStatement.setString(1, title);
            preparedStatement.execute();
            if (!contains(title)) {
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
    public Store[] getAll() {
        return DbStoreUtil.getAll().toArray(new Store[0]);
    }

    @Override
    public Store getById(int id) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "select * from stores s join addresses a on s.address_id = a.id where s.id = ?");
            preparedStatement.setInt(1, id);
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
                return store;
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
    public Store getByAddress(Address address) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "select * from stores s join addresses a on s.address_id = a.id where address_id = ?");
            preparedStatement.setInt(1, address.getId());
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Address newAddress = new Address(
                        resultSet.getInt(4),
                        resultSet.getString(5),
                        resultSet.getInt(6));
                Store store = new Store(
                        resultSet.getInt(1),
                        resultSet.getString(2),
                        newAddress);
                return store;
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
    public Store getByTitle(String title) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "select * from stores s join addresses a on s.address_id = a.id where title = ?");
            preparedStatement.setString(1, title);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Address newAddress = new Address(
                        resultSet.getInt(4),
                        resultSet.getString(5),
                        resultSet.getInt(6));
                Store store = new Store(
                        resultSet.getInt(1),
                        resultSet.getString(2),
                        newAddress);
                return store;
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
    public boolean contains(String title) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "select count(*) from stores s join addresses a on s.address_id = a.id where title = ?");
            preparedStatement.setString(1, title);
            ResultSet resultSet = preparedStatement.executeQuery();
            resultSet.next();
            if (resultSet.getInt(1) > 0) {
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
    public boolean contains(int id) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "select * from stores s join addresses a on s.address_id = a.id where a.id = ?");
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            return resultSet.next();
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
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "select * from stores s join addresses a on s.address_id = a.id where address_id = ?");
            preparedStatement.setInt(1, address.getId());
            ResultSet resultSet = preparedStatement.executeQuery();
            return resultSet.next();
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
