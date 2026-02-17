package com.cherepanov.lections_3.inheritance.services;

import com.cherepanov.lections_3.inheritance.Role;

public class RoleDao<T extends Role> {

    private final T[] roles;

    public RoleDao(T[] roles) {
        this.roles = roles;
    }

    public T getRoleWithEmail(String email) {
        for (T role : roles) {
            if (role.getEmail().equals(email)) {
                return role;
            }
        }

        return null;
    }

    public T[] getAllRoles() {
        return roles;
    }

    public void changePassword(String email, String oldPassword, String newPassword) {
        T foundRole = null;

        for (T role : roles) {
            if (role.getEmail().equals(email)) {
                foundRole = role;
                break;
            }
        }

        if (foundRole != null && foundRole.getPassword().equals(oldPassword)) {
            foundRole.setPassword(newPassword);
        }
    }
}
