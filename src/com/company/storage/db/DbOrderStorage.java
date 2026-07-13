package com.company.storage.db;

import com.company.entity.*;
import com.company.storage.OrderStorage;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DbOrderStorage implements OrderStorage {

    private final String url = "jdbc:postgresql://localhost:5432/postgres";
    private final String userConnect = "postgres";
    private final String passwordConnect = "password";
    private static final String INSERT_ADDRESS = "insert into addresses values (default,?, ?) returning id";

    @Override
    public void save(Order order) {
        Connection connection = null;
        int addressId = 0;
        try {

            connection = DriverManager.getConnection(url, userConnect, passwordConnect);

            connection.setAutoCommit(false);

            if (order.getAddress() != null) {
                PreparedStatement preparedStatement1 = connection.prepareStatement(INSERT_ADDRESS);
                preparedStatement1.setString(1, order.getAddress().getStreet());
                preparedStatement1.setInt(2, order.getAddress().getHome());
                ResultSet resultSet1 = preparedStatement1.executeQuery();
                resultSet1.next();
                addressId = resultSet1.getInt(1);
            }

            PreparedStatement preparedStatement = connection.prepareStatement("insert into orders " +
                    "values (default , ?, ?, ?, ?, ?) returning id");
            preparedStatement.setInt(1, order.getUser().getId());
            preparedStatement.setString(2, order.getStatus().name());
            preparedStatement.setString(3, order.getType().name());
            if (order.getType().name().equals("DELIVERY")) {
                preparedStatement.setInt(4, addressId);
                preparedStatement.setInt(5, 0);
            } else {
                preparedStatement.setInt(4, 0);
                preparedStatement.setInt(5, order.getStore().getId());
            }
            ResultSet resultSet1 = preparedStatement.executeQuery();
            int id = resultSet1.getInt(1);

            Book[] books = order.getBooks();
            boolean next = false;
            for (int i = 0; i < books.length; i++) {
                PreparedStatement preparedStatementBooks = connection.prepareStatement("insert into orders_books " +
                        "values (?, ?) returning id");
                preparedStatementBooks.setInt(1, id);
                preparedStatementBooks.setInt(2, books[i].getId());
                ResultSet resultSet = preparedStatementBooks.executeQuery();
                int orderId = resultSet.getInt(1);


                PreparedStatement preparedStatementCheck = connection.prepareStatement("select count(*) from orders_books ob" +
                        "                        left join books b on ob.book_id = b.id" +
                        "                        left join authors a2 on b.author_id = a2.id where order_id = ?");
                preparedStatementCheck.setInt(1, orderId );
                ResultSet resultSet2 = preparedStatementCheck.executeQuery();
                resultSet2.next();
                if (resultSet2.getInt(1) == books.length) {
                    next = true;
                }
            }
            boolean containsOrder = contains(id);
            if (containsOrder && next){
                connection.commit();
            } else {
                connection.rollback();
            }


        } catch (SQLException throwables) {
            try {
                connection.rollback();
            } catch (SQLException e) {
                e.printStackTrace();
            }
            throwables.printStackTrace();
        } finally {
            try {
                connection.close();
            } catch (SQLException throwables) {
                throwables.printStackTrace();
            }
            try {
                connection.setAutoCommit(true);
            } catch (SQLException throwables) {
                throwables.printStackTrace();
            }

        }
    }

    @Override
    public void updateStatus(int id, Status status) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            connection.setAutoCommit(false);
            PreparedStatement preparedStatement = connection.prepareStatement("update orsders set status = ? where id = ?");
            preparedStatement.setString(1, status.name());
            preparedStatement.setInt(2, id);
            preparedStatement.execute();

            PreparedStatement preparedStatementCheck = connection.prepareStatement("select * from orders where id = ? AND status = ?");
            preparedStatementCheck.setInt(1, id);
            preparedStatementCheck.setString(2, status.name());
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
    public void updateType(int id, Type type, Store s, Address a) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            connection.setAutoCommit(false);
            PreparedStatement preparedStatement = connection.prepareStatement("update orsders set type = ?, store_id = ?, address_id = ? where id = ?");
            preparedStatement.setString(1, type.name());
            if (type.name().equals("DELIVERY")) {
                preparedStatement.setInt(2, 0);
                preparedStatement.setInt(3, a.getId());
            } else {
                preparedStatement.setInt(2, s.getId());
                preparedStatement.setInt(3, 0);
            }
            preparedStatement.setInt(4, id);
            preparedStatement.execute();

            PreparedStatement preparedStatementCheck = connection.prepareStatement("select * from orders where id = ? AND type = ?");
            preparedStatementCheck.setInt(1, id);
            preparedStatementCheck.setString(2, type.name());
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
    public void addBook(int id, Book book) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            connection.setAutoCommit(false);

            PreparedStatement preparedStatement = connection.prepareStatement("insert into orders_books values (? , ?)");
            preparedStatement.setInt(1, id);
            preparedStatement.setInt(2, book.getId());
            preparedStatement.execute();

            PreparedStatement preparedStatementCheck = connection.prepareStatement("select * from orders_books where store_id = ? AND book_id = ?");
            preparedStatement.setInt(1, id);
            preparedStatementCheck.setInt(2, book.getId());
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
    public void deleteBook(int id, Book book) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            connection.setAutoCommit(false);
            PreparedStatement preparedStatement = connection.prepareStatement("delete from orders_books where book_id = ? and order_id = ?");
            preparedStatement.setInt(1, id);
            preparedStatement.execute();

            PreparedStatement preparedStatementCheck = connection.prepareStatement("select * from orders_books where order_id = ? AND book_id = ?");
            preparedStatementCheck.setInt(1, id);
            preparedStatement.setInt(2, book.getId());
            ResultSet resultSet = preparedStatementCheck.executeQuery();
            if (!resultSet.next()) {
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
    public void updateAddress(int id, Address address) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            connection.setAutoCommit(false);
            PreparedStatement preparedStatement = connection.prepareStatement("update orsders set address_id = ? where id = ?");
            preparedStatement.setInt(1, address.getId());
            preparedStatement.setInt(2, id);
            preparedStatement.execute();

            PreparedStatement preparedStatementCheck = connection.prepareStatement("select * from orders where id = ? AND address_id =?");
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
    public void updateStore(int id, Store store) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            connection.setAutoCommit(false);
            PreparedStatement preparedStatement = connection.prepareStatement("update orsders set store_id = ? where id = ?");
            preparedStatement.setInt(1, store.getId());
            preparedStatement.setInt(2, id);
            preparedStatement.execute();

            PreparedStatement preparedStatementCheck = connection.prepareStatement("select * from orders where id = ? AND store_id = ?");
            preparedStatementCheck.setInt(1, id);
            preparedStatementCheck.setInt(2, store.getId());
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
            PreparedStatement preparedStatement = connection.prepareStatement("delete from orders where id = ?");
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
    public void deleteByOrder(Order order) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            connection.setAutoCommit(false);
            PreparedStatement preparedStatement = connection.prepareStatement("delete from orders where id = ?");
            preparedStatement.setInt(1, order.getId());
            preparedStatement.execute();
            if (!contains(order)) {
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
    public Order[] getAll() {
        List<Order> orderList = new ArrayList<>();
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement("select * from orders o\n" +
                    "    join users u on o.user_id = u.id\n" +
                    "    left join addresses a on o.address_id = a.id" +
                    "    left join stores s on o.store_id = s.id" +
                    "    left join addresses a2 on s.address_id = a2.id");
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                List<Book> bookList = new ArrayList<>();
                PreparedStatement preparedStatementBooks = connection.prepareStatement("select * from orders_books ob" +
                        "    left join books b on ob.book_id = b.id" +
                        "    left join authors a2 on b.author_id = a2.id where order_id = ?");
                preparedStatementBooks.setInt(1, resultSet.getInt(1));
                ResultSet resultSetBooks = preparedStatementBooks.executeQuery();
                while (resultSetBooks.next()) {
                    Author author = new Author(
                            resultSetBooks.getInt(8),
                            resultSetBooks.getString(9),
                            resultSetBooks.getString(10));
                    Book book = new Book(
                            resultSetBooks.getInt(3),
                            resultSetBooks.getString(4),
                            resultSetBooks.getString(5),
                            author,
                            resultSetBooks.getInt(6));
                    bookList.add(book);
                }
                User user = new User(
                        resultSet.getInt(7),
                        resultSet.getString(8),
                        resultSet.getString(9),
                        resultSet.getString(10),
                        Role.valueOf(resultSet.getString(11)));
                if (resultSet.getString(4).equals("DELIVERY")) {
                    Address address = new Address(
                            resultSet.getInt(12),
                            resultSet.getString(13),
                            resultSet.getInt(14));
                    Order order = new Order(resultSet.getInt(1), user, bookList.toArray(new Book[0]), address);
                    order.setType(Type.DELIVERY);
                    order.setStore(null);
                    orderList.add(order);

                } else {
                    Address addressStore = new Address(
                            resultSet.getInt(18),
                            resultSet.getString(19),
                            resultSet.getInt(20));
                    Store store = new Store(
                            resultSet.getInt(15),
                            resultSet.getString(16),
                            addressStore);
                    Order orderStore = new Order(resultSet.getInt(1), user, bookList.toArray(new Book[0]), store);
                    orderStore.setType(Type.PICKUP);
                    orderStore.setAddress(null);
                    orderList.add(orderStore);
                }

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
        return orderList.toArray(new Order[0]);
    }

    @Override
    public Order[] getAllByUser(User user) {
        List<Order> orderList = new ArrayList<>();
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement("select * from orders o" +
                    "    join users u on o.user_id = u.id\n" +
                    "    left join addresses a on o.address_id = a.id" +
                    "    left join stores s on o.store_id = s.id" +
                    "    left join addresses a2 on s.address_id = a2.id where o.user_id = ? ");
            preparedStatement.setInt(1, user.getId());
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                List<Book> bookList = new ArrayList<>();
                PreparedStatement preparedStatementBooks = connection.prepareStatement("select * from orders_books ob\n" +
                        "    left join books b on ob.book_id = b.id\n" +
                        "    left join authors a2 on b.author_id = a2.id where order_id = ?;");
                preparedStatementBooks.setInt(1, resultSet.getInt(1));
                ResultSet resultSetBooks = preparedStatementBooks.executeQuery();
                while (resultSetBooks.next()) {
                    Author author = new Author(
                            resultSetBooks.getInt(8),
                            resultSetBooks.getString(9),
                            resultSetBooks.getString(10));
                    Book book = new Book(
                            resultSetBooks.getInt(3),
                            resultSetBooks.getString(4),
                            resultSetBooks.getString(5),
                            author,
                            resultSetBooks.getInt(6));
                    bookList.add(book);
                }
                User user1 = new User(
                        resultSet.getInt(7),
                        resultSet.getString(8),
                        resultSet.getString(9),
                        resultSet.getString(10),
                        Role.valueOf(resultSet.getString(11)));
                if (resultSet.getString(4).equals("DELIVERY")) {
                    Address address = new Address(
                            resultSet.getInt(12),
                            resultSet.getString(13),
                            resultSet.getInt(14));
                    Order order = new Order(resultSet.getInt(1), user1, bookList.toArray(new Book[0]), address);
                    order.setType(Type.DELIVERY);
                    order.setStore(null);
                    orderList.add(order);

                } else {
                    Address addressStore = new Address(
                            resultSet.getInt(18),
                            resultSet.getString(19),
                            resultSet.getInt(20));
                    Store store = new Store(
                            resultSet.getInt(15),
                            resultSet.getString(16),
                            addressStore);
                    Order orderStore = new Order(resultSet.getInt(1), user1, bookList.toArray(new Book[0]), store);
                    orderStore.setType(Type.PICKUP);
                    orderStore.setAddress(null);
                    orderList.add(orderStore);
                }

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
        return orderList.toArray(new Order[0]);
    }

    @Override
    public Order[] getAllByAddress(Address address) {
        List<Order> orderList = new ArrayList<>();
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement("select * from orders o" +
                    "    join users u on o.user_id = u.id\n" +
                    "    left join addresses a on o.address_id = a.id" +
                    "    left join stores s on o.store_id = s.id" +
                    "    left join addresses a2 on s.address_id = a2.id where o.address_id = ? ");
            preparedStatement.setInt(1, address.getId());
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                List<Book> bookList = new ArrayList<>();
                PreparedStatement preparedStatementBooks = connection.prepareStatement("select * from orders_books ob\n" +
                        "    left join books b on ob.book_id = b.id\n" +
                        "    left join authors a2 on b.author_id = a2.id where order_id = ?;");
                preparedStatementBooks.setInt(1, resultSet.getInt(1));
                ResultSet resultSetBooks = preparedStatementBooks.executeQuery();
                while (resultSetBooks.next()) {
                    Author author = new Author(
                            resultSetBooks.getInt(8),
                            resultSetBooks.getString(9),
                            resultSetBooks.getString(10));
                    Book book = new Book(
                            resultSetBooks.getInt(3),
                            resultSetBooks.getString(4),
                            resultSetBooks.getString(5),
                            author,
                            resultSetBooks.getInt(6));
                    bookList.add(book);
                }
                User user1 = new User(
                        resultSet.getInt(7),
                        resultSet.getString(8),
                        resultSet.getString(9),
                        resultSet.getString(10),
                        Role.valueOf(resultSet.getString(11)));
                if (resultSet.getString(4).equals("DELIVERY")) {
                    Address address1 = new Address(
                            resultSet.getInt(12),
                            resultSet.getString(13),
                            resultSet.getInt(14));
                    Order order = new Order(resultSet.getInt(1), user1, bookList.toArray(new Book[0]), address1);
                    order.setType(Type.DELIVERY);
                    order.setStore(null);
                    orderList.add(order);

                } else {
                    Address addressStore = new Address(
                            resultSet.getInt(18),
                            resultSet.getString(19),
                            resultSet.getInt(20));
                    Store store = new Store(
                            resultSet.getInt(15),
                            resultSet.getString(16),
                            addressStore);
                    Order orderStore = new Order(resultSet.getInt(1), user1, bookList.toArray(new Book[0]), store);
                    orderStore.setType(Type.PICKUP);
                    orderStore.setAddress(null);
                    orderList.add(orderStore);
                }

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
        return orderList.toArray(new Order[0]);
    }

    @Override
    public Order[] getAllByStore(Store store) {
        List<Order> orderList = new ArrayList<>();
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement("select * from orders o" +
                    "    join users u on o.user_id = u.id\n" +
                    "    left join addresses a on o.address_id = a.id" +
                    "    left join stores s on o.store_id = s.id" +
                    "    left join addresses a2 on s.address_id = a2.id where o.store_id = ? ");
            preparedStatement.setInt(1, store.getId());
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                List<Book> bookList = new ArrayList<>();
                PreparedStatement preparedStatementBooks = connection.prepareStatement("select * from orders_books ob\n" +
                        "    left join books b on ob.book_id = b.id\n" +
                        "    left join authors a2 on b.author_id = a2.id where order_id = ?;");
                preparedStatementBooks.setInt(1, resultSet.getInt(1));
                ResultSet resultSetBooks = preparedStatementBooks.executeQuery();
                while (resultSetBooks.next()) {
                    Author author = new Author(
                            resultSetBooks.getInt(8),
                            resultSetBooks.getString(9),
                            resultSetBooks.getString(10));
                    Book book = new Book(
                            resultSetBooks.getInt(3),
                            resultSetBooks.getString(4),
                            resultSetBooks.getString(5),
                            author,
                            resultSetBooks.getInt(6));
                    bookList.add(book);
                }
                User user1 = new User(
                        resultSet.getInt(7),
                        resultSet.getString(8),
                        resultSet.getString(9),
                        resultSet.getString(10),
                        Role.valueOf(resultSet.getString(11)));
                if (resultSet.getString(4).equals("DELIVERY")) {
                    Address address = new Address(
                            resultSet.getInt(12),
                            resultSet.getString(13),
                            resultSet.getInt(14));
                    Order order = new Order(resultSet.getInt(1), user1, bookList.toArray(new Book[0]), address);
                    order.setType(Type.DELIVERY);
                    order.setStore(null);
                    orderList.add(order);

                } else {
                    Address addressStore = new Address(
                            resultSet.getInt(18),
                            resultSet.getString(19),
                            resultSet.getInt(20));
                    Store store1 = new Store(
                            resultSet.getInt(15),
                            resultSet.getString(16),
                            addressStore);
                    Order orderStore = new Order(resultSet.getInt(1), user1, bookList.toArray(new Book[0]), store1);
                    orderStore.setType(Type.PICKUP);
                    orderStore.setAddress(null);
                    orderList.add(orderStore);
                }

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
        return orderList.toArray(new Order[0]);
    }

    @Override
    public Order[] getAllByStatus(Status status) {
        List<Order> orderList = new ArrayList<>();
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement("select * from orders o" +
                    "    join users u on o.user_id = u.id" +
                    "    left join addresses a on o.address_id = a.id" +
                    "    left join stores s on o.store_id = s.id" +
                    "    left join addresses a2 on s.address_id = a2.id where o.status = ? ");
            preparedStatement.setString(1, status.name());
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                List<Book> bookList = new ArrayList<>();
                PreparedStatement preparedStatementBooks = connection.prepareStatement("select * from orders_books ob" +
                        "    left join books b on ob.book_id = b.id" +
                        "    left join authors a2 on b.author_id = a2.id where order_id = ?;");
                preparedStatementBooks.setInt(1, resultSet.getInt(1));
                ResultSet resultSetBooks = preparedStatementBooks.executeQuery();
                while (resultSetBooks.next()) {
                    Author author = new Author(
                            resultSetBooks.getInt(8),
                            resultSetBooks.getString(9),
                            resultSetBooks.getString(10));
                    Book book = new Book(
                            resultSetBooks.getInt(3),
                            resultSetBooks.getString(4),
                            resultSetBooks.getString(5),
                            author,
                            resultSetBooks.getInt(6));
                    bookList.add(book);
                }
                User user1 = new User(
                        resultSet.getInt(7),
                        resultSet.getString(8),
                        resultSet.getString(9),
                        resultSet.getString(10),
                        Role.valueOf(resultSet.getString(11)));
                if (resultSet.getString(4).equals("DELIVERY")) {
                    Address address = new Address(
                            resultSet.getInt(12),
                            resultSet.getString(13),
                            resultSet.getInt(14));
                    Order order = new Order(resultSet.getInt(1), user1, bookList.toArray(new Book[0]), address);
                    order.setType(Type.DELIVERY);
                    order.setStore(null);
                    orderList.add(order);

                } else {
                    Address addressStore = new Address(
                            resultSet.getInt(18),
                            resultSet.getString(19),
                            resultSet.getInt(20));
                    Store store = new Store(
                            resultSet.getInt(15),
                            resultSet.getString(16),
                            addressStore);
                    Order orderStore = new Order(resultSet.getInt(1), user1, bookList.toArray(new Book[0]), store);
                    orderStore.setType(Type.PICKUP);
                    orderStore.setAddress(null);
                    orderList.add(orderStore);
                }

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
        return orderList.toArray(new Order[0]);
    }

    @Override
    public Order[] getAllByType(Type type) {
        List<Order> orderList = new ArrayList<>();
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement("select * from orders o" +
                    "    join users u on o.user_id = u.id" +
                    "    left join addresses a on o.address_id = a.id" +
                    "    left join stores s on o.store_id = s.id" +
                    "    left join addresses a2 on s.address_id = a2.id where o.type = ? ");
            preparedStatement.setString(1, type.name());
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                List<Book> bookList = new ArrayList<>();
                PreparedStatement preparedStatementBooks = connection.prepareStatement("select * from orders_books ob" +
                        "    left join books b on ob.book_id = b.id" +
                        "    left join authors a2 on b.author_id = a2.id where order_id = ?;");
                preparedStatementBooks.setInt(1, resultSet.getInt(1));
                ResultSet resultSetBooks = preparedStatementBooks.executeQuery();
                while (resultSetBooks.next()) {
                    Author author = new Author(
                            resultSetBooks.getInt(8),
                            resultSetBooks.getString(9),
                            resultSetBooks.getString(10));
                    Book book = new Book(
                            resultSetBooks.getInt(3),
                            resultSetBooks.getString(4),
                            resultSetBooks.getString(5),
                            author,
                            resultSetBooks.getInt(6));
                    bookList.add(book);
                }
                User user1 = new User(
                        resultSet.getInt(7),
                        resultSet.getString(8),
                        resultSet.getString(9),
                        resultSet.getString(10),
                        Role.valueOf(resultSet.getString(11)));
                if (resultSet.getString(4).equals("DELIVERY")) {
                    Address address = new Address(
                            resultSet.getInt(12),
                            resultSet.getString(13),
                            resultSet.getInt(14));
                    Order order = new Order(resultSet.getInt(1), user1, bookList.toArray(new Book[0]), address);
                    order.setType(Type.DELIVERY);
                    order.setStore(null);
                    orderList.add(order);

                } else {
                    Address addressStore = new Address(
                            resultSet.getInt(18),
                            resultSet.getString(19),
                            resultSet.getInt(20));
                    Store store = new Store(
                            resultSet.getInt(15),
                            resultSet.getString(16),
                            addressStore);
                    Order orderStore = new Order(resultSet.getInt(1), user1, bookList.toArray(new Book[0]), store);
                    orderStore.setType(Type.PICKUP);
                    orderStore.setAddress(null);
                    orderList.add(orderStore);
                }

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
        return orderList.toArray(new Order[0]);
    }

    @Override
    public Order getById(int id) {

        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement("select * from orders o" +
                    "    join users u on o.user_id = u.id" +
                    "    left join addresses a on o.address_id = a.id" +
                    "    left join stores s on o.store_id = s.id" +
                    "    left join addresses a2 on s.address_id = a2.id where o.id = ? ");
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                List<Book> bookList = new ArrayList<>();
                PreparedStatement preparedStatementBooks = connection.prepareStatement("select * from orders_books ob" +
                        "    left join books b on ob.book_id = b.id" +
                        "    left join authors a2 on b.author_id = a2.id where order_id = ?;");
                preparedStatementBooks.setInt(1, resultSet.getInt(1));
                ResultSet resultSetBooks = preparedStatementBooks.executeQuery();
                while (resultSetBooks.next()) {
                    Author author = new Author(
                            resultSetBooks.getInt(8),
                            resultSetBooks.getString(9),
                            resultSetBooks.getString(10));
                    Book book = new Book(
                            resultSetBooks.getInt(3),
                            resultSetBooks.getString(4),
                            resultSetBooks.getString(5),
                            author,
                            resultSetBooks.getInt(6));
                    bookList.add(book);
                }
                User user1 = new User(
                        resultSet.getInt(7),
                        resultSet.getString(8),
                        resultSet.getString(9),
                        resultSet.getString(10),
                        Role.valueOf(resultSet.getString(11)));
                if (resultSet.getString(4).equals("DELIVERY")) {
                    Address address = new Address(
                            resultSet.getInt(12),
                            resultSet.getString(13),
                            resultSet.getInt(14));
                    Order order = new Order(resultSet.getInt(1), user1, bookList.toArray(new Book[0]), address);
                    order.setType(Type.DELIVERY);
                    order.setStore(null);
                    return order;

                } else {
                    Address addressStore = new Address(
                            resultSet.getInt(18),
                            resultSet.getString(19),
                            resultSet.getInt(20));
                    Store store = new Store(
                            resultSet.getInt(15),
                            resultSet.getString(16),
                            addressStore);
                    Order orderStore = new Order(resultSet.getInt(1), user1, bookList.toArray(new Book[0]), store);
                    orderStore.setType(Type.PICKUP);
                    orderStore.setAddress(null);
                    return orderStore;
                }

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
            PreparedStatement preparedStatement = connection.prepareStatement("select * from orders where id = ?");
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
    public boolean contains(Order order) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement("select * from orders where id = ?");
            preparedStatement.setInt(1, order.getId());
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
            PreparedStatement preparedStatement = connection.prepareStatement("select * from orders where address_id = ?");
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

    @Override
    public boolean contains(User user) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement("select * from orders where user_id = ?");
            preparedStatement.setInt(1, user.getId());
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
    public boolean contains(Store store) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, userConnect, passwordConnect);
            PreparedStatement preparedStatement = connection.prepareStatement("select * from orders where store_id = ?");
            preparedStatement.setInt(1, store.getId());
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
