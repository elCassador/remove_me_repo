package com.cherepanov.lections_3.inheritance.services;

import com.cherepanov.lections_3.inheritance.User;

public class UserDao extends RoleDao<User> {

    private User[] users;

    public UserDao(User[] roles) {
        super(roles);
    }

    public void deleteUser(String email) {
        System.out.printf("User with email %s was deleted\n", email);;
    }
}
