package com.company.storage.db;

import com.company.entity.Role;
import com.company.entity.User;
import com.company.storage.UserStorage;

import java.sql.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DbUserStorage implements UserStorage {
    private final String url = "jdbc:postgresql://localhost:5432/postgres";
    private final String userConnect = "postgres";
    private final String passwordConnect = "password";


    @Override
    public void save(User user) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement("insert into users values (default, ?, ?, ?, ?)");
            preparedStatement.setString(1, user.getName());
            preparedStatement.setString(2, user.getLogin());
            preparedStatement.setString(3, user.getPassword());
            preparedStatement.setString(4, user.getRole().name());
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
    public void deleteById(int id) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            connection.setAutoCommit(false);
            PreparedStatement preparedStatement = connection.prepareStatement("delete from users where id = ?");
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
    public void deleteByLogin(String login) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            connection.setAutoCommit(false);
            PreparedStatement preparedStatement = connection.prepareStatement("delete from users where login = ?");
            preparedStatement.setString(1, login);
            preparedStatement.execute();
            if (!contains(login)) {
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
    public void updatePassword(int id, String password) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            connection.setAutoCommit(false);
            PreparedStatement preparedStatement = connection.prepareStatement("update users set password = ? where id = ?");
            preparedStatement.setString(1, password);
            preparedStatement.setInt(2, id);
            preparedStatement.execute();

            PreparedStatement preparedStatementCheck = connection.prepareStatement("select  * from users where id = ? AND password = ?");
            preparedStatementCheck.setInt(1, id);
            preparedStatementCheck.setString(2, password);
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
    public void updateName(int id, String name) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            connection.setAutoCommit(false);
            PreparedStatement preparedStatement = connection.prepareStatement("update users set name = ? where id = ?");
            preparedStatement.setString(1, name);
            preparedStatement.setInt(2, id);
            preparedStatement.execute();
            PreparedStatement preparedStatementCheck = connection.prepareStatement("select * from users where id = ? AND name = ?");
            preparedStatementCheck.setInt(1, id);
            preparedStatementCheck.setString(2, name);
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
    public void updateLogin(int id, String login) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            connection.setAutoCommit(false);
            PreparedStatement preparedStatement = connection.prepareStatement("update users set login = ? where id = ?");
            preparedStatement.setString(1, login);
            preparedStatement.setInt(2, id);
            preparedStatement.execute();
            PreparedStatement preparedStatementCheck = connection.prepareStatement("select * from users where id = ? AND login = ?");
            preparedStatementCheck.setInt(1, id);
            preparedStatementCheck.setString(2, login);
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
    public User[] getAll() {
        return DbUsersUtil.getAll().toArray(new User[0]);
    }

    @Override
    public User[] getAllByName(String name) {
        List<User> list = new ArrayList<>();
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement("select * from users where name = ?");
            preparedStatement.setString(1, name);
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
        return list.toArray(new User[0]);
    }

    @Override
    public User getById(int id) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement("select * from users where id = ?");
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                User user = new User(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getString("login"),
                        resultSet.getString("password"),
                        Role.valueOf(resultSet.getString("role")));
                return user;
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
    public User getByLogin(String login) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement("select * from users where login = ?");
            preparedStatement.setString(1, login);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                User user = new User(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getString("login"),
                        resultSet.getString("password"),
                        Role.valueOf(resultSet.getString("role")));
                return user;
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
    public boolean contains(String login) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement("select * from users where login = ?");
            preparedStatement.setString(1, login);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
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
            PreparedStatement preparedStatement = connection.prepareStatement("select * from users where id = ?");
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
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
