package org.example;

import java.util.List;

public class User {

    private int userId;
    private Address address;
    private String username;
    private Cart cart;
    private List<Integer> orderList;

    public User(int userId, String username, Address address) {
        this.userId = userId;
        this.username = username;
        this.address = address;
        this.cart = new Cart();
    }

    public int getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public Cart getCart() {
        return cart;
    }

    public List<Integer> getOrderList() {
        return orderList;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }
}
