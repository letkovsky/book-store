package com.company.storage.db;

import com.company.entity.Author;
import com.company.entity.Book;
import com.company.storage.BookStorage;

import java.net.InetSocketAddress;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DbBookStorage implements BookStorage {

    private final String url = "jdbc:postgresql://localhost:5432/postgres";
    private final String userConnect = "postgres";
    private final String passwordConnect = "password";


    @Override
    public void save(Book book) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement("insert into books values (default , ?, ?, ?, ?)");
            preparedStatement.setString(1, book.getTitle());
            preparedStatement.setString(2, book.getDescription());
            preparedStatement.setInt(3, book.getPrice());
            preparedStatement.setInt(4, book.getAuthor().getId());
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
    public void delete(int id) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            connection.setAutoCommit(false);
            PreparedStatement preparedStatement = connection.prepareStatement("delete from books where id = ?");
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
    public void delete(String title) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            connection.setAutoCommit(false);
            PreparedStatement preparedStatement = connection.prepareStatement("delete from books where title = ?");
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
    public void updateTitle(int id, String newTitle) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            connection.setAutoCommit(false);
            PreparedStatement preparedStatement = connection.prepareStatement("update books set title = ? where id = ?");
            preparedStatement.setString(1, newTitle);
            preparedStatement.setInt(2, id);
            preparedStatement.execute();

            PreparedStatement preparedStatementCheck = connection.prepareStatement("select * from books where id = ? AND title = ?");
            preparedStatementCheck.setInt(1, id);
            preparedStatementCheck.setString(2, newTitle);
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
    public void updateDescription(int id, String newDescription) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            connection.setAutoCommit(false);
            PreparedStatement preparedStatement = connection.prepareStatement("update books set description = ? where id = ?");
            preparedStatement.setString(1, newDescription);
            preparedStatement.setInt(2, id);
            preparedStatement.execute();

            PreparedStatement preparedStatementCheck = connection.prepareStatement("select * from books where id =? AND description = ?");
            preparedStatementCheck.setInt(1, id);
            preparedStatementCheck.setString(2, newDescription);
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
    public void updateAuthor(int id, Author newAuthor) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            connection.setAutoCommit(false);
            PreparedStatement preparedStatement = connection.prepareStatement("update books set author_id = ? where id = ?");
            preparedStatement.setInt(1, newAuthor.getId());
            preparedStatement.setInt(2, id);
            preparedStatement.execute();

            PreparedStatement preparedStatementCheck = connection.prepareStatement("select * from books where id = ? AND author_id = ?");
            preparedStatementCheck.setInt(1, id);
            preparedStatementCheck.setInt(2, newAuthor.getId());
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
    public void updatePrice(int id, int newPrice) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            connection.setAutoCommit(false);
            PreparedStatement preparedStatement = connection.prepareStatement("update books set price = ? where id = ?");
            preparedStatement.setInt(1, newPrice);
            preparedStatement.setInt(2, id);
            preparedStatement.execute();

            PreparedStatement preparedStatementCheck = connection.prepareStatement("select * from books where id = ? AND price = ?");
            preparedStatementCheck.setInt(1, id);
            preparedStatementCheck.setInt(2, newPrice);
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
    public Book[] getAll() {
       return DbBookUtil.getAll().toArray(new Book[0]);
    }

    @Override
    public Book getById(int id) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "select * from books b join authors a on b.author_id = a.id where b.id = ?");
            preparedStatement.setInt(1, id);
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
                return book;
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
    public Book getByTitle(String title) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "select * from books b join authors a on b.author_id = a.id where title = ?");
            preparedStatement.setString(1, title);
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
                return book;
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
    public Book[] getAllByPrice(int price) {
        List<Book> list = new ArrayList<>();
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement("select * from books b join authors a on b.author_id = a.id where price = ?");
            preparedStatement.setInt(1, price);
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
        return list.toArray(new Book[0]);
    }

    @Override
    public Book[] getAllByAuthor(Author author) {
        List<Book> list = new ArrayList<>();
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "select * from books b join authors a on b.author_id = a.id where a.id = ?");
            preparedStatement.setInt(1, author.getId());
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                Author author1 = new Author(
                        resultSet.getInt(6),
                        resultSet.getString(7),
                        resultSet.getString(8));
                Book book = new Book(
                        resultSet.getInt(1),
                        resultSet.getString(2),
                        resultSet.getString(3),
                        author1,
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
        return list.toArray(new Book[0]);
    }

    @Override
    public boolean contains(String title) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "select * from books b join authors a on b.author_id = a.id where title = ?");
            preparedStatement.setString(1, title);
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
    public boolean contains(int id) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "select count(*) from books b join authors a on b.author_id = a.id where b.id = ?");
            preparedStatement.setInt(1, id);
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
