package com.cherepanov.LR_1;

import java.util.Objects;

public class Employee {

    private String name;
    private String username;
    private int permissions;
    private double salary;

    public Employee(String name, String username, int permissions, double salary) {
        this.name = name;
        this.username = username;
        this.permissions = permissions;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getPermissions() {
        return permissions;
    }

    public void setPermissions(int permissions) {
        this.permissions = permissions;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", username='" + username + '\'' +
                ", permissions=" + permissions +
                ", salary=" + salary +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return permissions == employee.permissions && Double.compare(salary, employee.salary) == 0 && Objects.equals(name, employee.name) && Objects.equals(username, employee.username);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, username, permissions, salary);
    }
}
