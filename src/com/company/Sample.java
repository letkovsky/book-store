package com.company;

import javax.security.auth.login.AccountLockedException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Sample {

    static class Address{
        int id;
        String street;
        int home;

        public Address(String street, int home) {
            this.street = street;
            this.home = home;
        }

        public Address(int id, String street, int home) {
            this.id = id;
            this.street = street;
            this.home = home;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getStreet() {
            return street;
        }

        public void setStreet(String street) {
            this.street = street;
        }

        public int getHome() {
            return home;
        }

        public void setHome(int home) {
            this.home = home;
        }

        @Override
        public String toString() {
            return "Address{" +
                    "id=" + id +
                    ", street='" + street + '\'' +
                    ", home=" + home +
                    '}';
        }
    }

    static class User {
        int id;
        String name;
        String login;
        String password;
        Address address;

        public Address getAddress() {
            return address;
        }

        public void setAddress(Address address) {
            this.address = address;
        }

        public User() {
        }

        public User(String name, String login, String password, Address address) {
            this.name = name;
            this.login = login;
            this.password = password;
            this.address = address;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getLogin() {
            return login;
        }

        public void setLogin(String login) {
            this.login = login;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }

        @Override
        public String toString() {
            return "User{" +
                    "id=" + id +
                    ", name='" + name + '\'' +
                    ", login='" + login + '\'' +
                    ", password='" + password + '\'' +
                    ", address=" + address +
                    '}';
        }
    }

    //connection
    //statement
    //prepare statement
    //result set
    public static void main(String[] args) throws SQLException {
//        Connection connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "password");
////        Statement statement = connection.createStatement();
////        statement.execute("insert into users values(default , 'test', 'test', 'test')");
////        statement.close();
////        Statement statement1 = connection.createStatement();
////        statement1.execute("insert into users values(default , 'test', 'test', 'test')");
////        PreparedStatement preparedStatement = connection.prepareStatement("insert into users values(default, ?, ?, ?)");
////        preparedStatement.setString(1, "Test");
////        preparedStatement.setString(2, "test");
////        preparedStatement.setString(3, "test");
////        preparedStatement.execute();
//
//        PreparedStatement preparedStatement = connection.prepareStatement("select * from users where id = ?");
//        preparedStatement.setInt(1, 9);
//        ResultSet resultSet = preparedStatement.executeQuery();
//        List<User> users = new ArrayList<>();
//        while (resultSet.next()) {
//            User user = new User();
//            user.setId(resultSet.getInt("id"));
//            user.setLogin(resultSet.getString(3));
//            user.setName(resultSet.getString(2));
//            user.setPassword(resultSet.getString(4));
//            users.add(user);
//        }
//        System.out.println(users);
//
//
//
//
//
//        connection.close();
        Sample sample = new Sample();

        System.out.println(sample.getByLogin("user"));

        System.out.println(sample.getAll());


    }

    public void save(Address address){
        Connection connection = null;
        try {
            connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "password");
            PreparedStatement preparedStatement = connection.prepareStatement("insert into addresses values (default , ? , ?)");
            preparedStatement.setString(1, address.getStreet());
            preparedStatement.setInt(2, address.getHome());
            preparedStatement.execute();
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }finally {
            try {
                connection.close();
            } catch (SQLException throwables) {
                throwables.printStackTrace();
            }
        }

    }

    public void save(User user) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "password");
            PreparedStatement preparedStatement = connection.prepareStatement("insert into users values (default , ? , ? , ?, ?)");
            preparedStatement.setString(1, user.getName());
            preparedStatement.setString(2, user.getLogin());
            preparedStatement.setString(3, user.getPassword());
            preparedStatement.setInt(4, user.getAddress().getId());
            preparedStatement.execute();
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }finally {
            try {
                connection.close();
            } catch (SQLException throwables) {
                throwables.printStackTrace();
            }
        }


    }

    public void updateName(int id, String name) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "password");
            PreparedStatement preparedStatement = connection.prepareStatement("update users set name = ? where id = ?");
            preparedStatement.setString(1, name);
            preparedStatement.setInt(2, id);
            preparedStatement.execute();

        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }finally {
            try {
                connection.close();
            } catch (SQLException throwables) {
                throwables.printStackTrace();
            }
        }
    }

    public void updatePassword(int id, String password) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "password");
            PreparedStatement preparedStatement = connection.prepareStatement("update users set password = ? where id = ?");
            preparedStatement.setString(1, password);
            preparedStatement.setInt(2, id);
            preparedStatement.execute();

        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }finally {
            try {
                connection.close();
            } catch (SQLException throwables) {
                throwables.printStackTrace();
            }
        }
    }

    public void delete(int id) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "password");
            PreparedStatement preparedStatement = connection.prepareStatement("delete from users where id = ?");
            preparedStatement.setInt(1, id);
            preparedStatement.execute();

        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }finally {
            try {
                connection.close();
            } catch (SQLException throwables) {
                throwables.printStackTrace();
            }
        }


    }

    public void delete(String login) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "password");
            PreparedStatement preparedStatement = connection.prepareStatement("delete from users where login = ?");
            preparedStatement.setString(1, login);
            preparedStatement.execute();

        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }finally {
            try {
                connection.close();
            } catch (SQLException throwables) {
                throwables.printStackTrace();
            }
        }
    }

    public List<User> getAll() {
        List<User> all = new ArrayList<>();
        Connection connection = null;
        try {
            connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "password");
            PreparedStatement preparedStatement = connection.prepareStatement("select * from users u join addresses a on u.address_id = a.id");
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                User user = new User();
                user.setId(resultSet.getInt(1));
                user.setName(resultSet.getString(2));
                user.setLogin(resultSet.getString(3));
                user.setPassword(resultSet.getString(4));
                Address address = new Address(resultSet.getInt(6),resultSet.getString(7), resultSet.getInt(8));
                user.setAddress(address);
                all.add(user);
            }

        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }finally {
            try {
                connection.close();
            } catch (SQLException throwables) {
                throwables.printStackTrace();
            }
        }
        return all;
    }

    public User getByLogin(String login) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "password");
            PreparedStatement preparedStatement = connection.prepareStatement("select * from users u join addresses a on u.address_id = a.id where login = ?");
            preparedStatement.setString(1,login);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                User user = new User();
                user.setId(resultSet.getInt(1));
                user.setName(resultSet.getString(2));
                user.setLogin(resultSet.getString(3));
                user.setPassword(resultSet.getString(4));
                Address address = new Address(resultSet.getInt(6),resultSet.getString(7), resultSet.getInt(8));
                user.setAddress(address);
                return user;
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }finally {
            try {
                connection.close();
            } catch (SQLException throwables) {
                throwables.printStackTrace();
            }
        }
        return null;
    }

    public User getById(int id) {
        return null;
    }

    public boolean contains(int id) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "password");
            PreparedStatement preparedStatement = connection.prepareStatement("select * from users where id = ?");
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) return true;

        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }finally {
            try {
                connection.close();
            } catch (SQLException throwables) {
                throwables.printStackTrace();
            }
        }
        return false;
    }

    public boolean contains(String login) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "password");
            PreparedStatement preparedStatement = connection.prepareStatement("select * from users where login = ?");
            preparedStatement.setString(1, login);
            ResultSet resultSet = preparedStatement.executeQuery();
            return resultSet.next();

        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }finally {
            try {
                connection.close();
            } catch (SQLException throwables) {
                throwables.printStackTrace();
            }
        }
        return false;
    }

}
