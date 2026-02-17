package com.cherepanov.lection3;

import java.util.Arrays;
import java.util.List;

public class OurOwnNotPrimitiveClass extends Object {

    private String name;
    private int age;
    private Role[] roles;
    private List<Role> roleList;

    public OurOwnNotPrimitiveClass() {
    }

    public OurOwnNotPrimitiveClass(String name, int age, Role[] roles) {
        this.name = name;
        this.age = age;
        this.roles = roles;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Role[] getRoles() {
        return roles;
    }

    public void setRoles(Role[] roles) {
        this.roles = roles;
    }

    public void setRoleList(List<Role> roleList) {
        this.roleList = roleList;
    }

    public List<Role> getRoleList() {
        return roleList;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("OurOwnNotPrimitiveClass [name=");
        builder.append(name);
        builder.append(", age=");
        builder.append(age);
        builder.append(", roles=");

        for (Role role : roles) {
            builder.append(role);
        }

        builder.append("]");
        return builder.toString();
    }

    @Override
    protected OurOwnNotPrimitiveClass clone() {

        Role[] roles = new Role[3];
        roles[0] = this.roles[0].clone();
        roles[1] = this.roles[1].clone();
        roles[2] = this.roles[2].clone();

        return new OurOwnNotPrimitiveClass(name, age, roles);
    }
}
