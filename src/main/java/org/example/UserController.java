package org.example;

import java.util.ArrayList;
import java.util.List;

public class UserController {

    private List<User> userList;

    public UserController() {
        userList = new ArrayList<>();
    }

    public UserController(List<User> userList) {
        this.userList = userList;
    }

    public void addUser(User user) {
        userList.add(user);
    }

    public void removeUser(User user) {
        userList.remove(user);
    }

    public User getUser(int userId) {
        return userList.stream().filter(user -> user.getUserId() == userId).findFirst().get();
    }
 }
