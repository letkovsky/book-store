package com.company.entity;

import java.util.Objects;

public class Session {
    private User user;
    private Basket basket;

    public Session(User user, Basket basket) {
        this.user = user;
        this.basket = basket;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Basket getBasket() {
        return basket;
    }

    public void setBasket(Basket basket) {
        this.basket = basket;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Session session = (Session) o;
        return Objects.equals(user, session.user) &&
                Objects.equals(basket, session.basket);
    }

    @Override
    public int hashCode() {
        return Objects.hash(user, basket);
    }

    @Override
    public String toString() {
        return "Session{" +
                "user=" + user +
                ", basket=" + basket +
                '}';
    }
}
