package com.cherepanov.lections_3.inheritance;

import java.util.Arrays;

public class Trainer extends Role {

    private String[] trainings;

    public Trainer(String username, String email, String firstName, String lastName, String password, String[] trainings) {
        super(username, email, firstName, lastName, password);
        this.trainings = trainings;
    }

    public String[] getTrainings() {
        return trainings;
    }

    public void setTrainings(String[] trainings) {
        this.trainings = trainings;
    }

    @Override
    public String toString() {
        return "Trainer{" +
                "trainings=" + Arrays.toString(trainings) +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
