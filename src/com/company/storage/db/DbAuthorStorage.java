package com.company.storage.db;

import com.company.entity.Author;
import com.company.storage.AuthorStorage;
import jdk.dynalink.linker.LinkerServices;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DbAuthorStorage implements AuthorStorage {
    private final String url = "jdbc:postgresql://localhost:5432/postgres";
    private final String userConnect = "postgres";
    private final String passwordConnect = "password";


    @Override
    public void save(Author author) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement("insert into authors values (default , ?,?)");
            preparedStatement.setString(1, author.getName());
            preparedStatement.setString(2, author.getDescription());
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
    public void updateName(int id, String name) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            connection.setAutoCommit(false);
            PreparedStatement preparedStatement = connection.prepareStatement("update authors set name = ? where id = ?");
            preparedStatement.setString(1, name);
            preparedStatement.setInt(2, id);
            preparedStatement.execute();

            PreparedStatement preparedStatementCheck = connection.prepareStatement("select * from authors where id = ? AND name = ?");
            preparedStatementCheck.setInt(1, id);
            preparedStatement.setString(2, name);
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
    public void updateDescription(int id, String description) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            connection.setAutoCommit(false);
            PreparedStatement preparedStatement = connection.prepareStatement("update authors set description = ? where id = ?");
            preparedStatement.setString(1, description);
            preparedStatement.setInt(2, id);
            preparedStatement.execute();
            PreparedStatement preparedStatementCheck = connection.prepareStatement("select * from authors " +
                    "where id = ? AND description = ?");
            preparedStatementCheck.setInt(1, id);
            preparedStatement.setString(2, description);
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
    public void delete(int id) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            connection.setAutoCommit(false);
            PreparedStatement preparedStatement = connection.prepareStatement("delete from authors where id = ?");
            preparedStatement.setInt(1, id);
            preparedStatement.execute();

            if (contains(id)) {
                connection.commit();
            }else {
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
    public void delete(String name) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            connection.setAutoCommit(false);
            PreparedStatement preparedStatement = connection.prepareStatement("delete from authors where name = ?");
            preparedStatement.setString(1, name);
            preparedStatement.execute();

            PreparedStatement preparedStatementCheck = connection.prepareStatement("select * from authors where name = ?");
            preparedStatementCheck.setString(1, name);
            ResultSet resultSet = preparedStatementCheck.executeQuery();
            if (resultSet.next()) {
                connection.commit();
            } else{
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
    public Author[] getAll() {
        return DbAuthorsUtil.getAll().toArray(new Author[0]);
    }

    @Override
    public Author getById(int id) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement("select * from authors where id = ?");
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Author author = new Author(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getString("description"));
                return author;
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
    public Author getByName(String name) {

        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement("select * from authors where name = ?");
            preparedStatement.setString(1, name);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Author author = new Author(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getString("description"));
                return author;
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
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement("select * from authors where id = ?");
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
    public boolean contains(String name) {

        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement("select count(*) from authors where name = ?");
            preparedStatement.setString(1, name);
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
}
