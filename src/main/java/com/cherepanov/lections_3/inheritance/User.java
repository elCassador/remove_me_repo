package com.cherepanov.lections_3.inheritance;

import java.time.LocalDateTime;
import java.util.Arrays;

public class User extends Role {

    private int age;
    private String phoneNumber;
    private String[] trainersIds;
    private String[] trainings;
    private LocalDateTime lastTraining;

    public User(String username, String email, String firstName, String lastName, String password, int age,
                String phoneNumber, String[] trainersIds, String[] trainings, LocalDateTime lastTraining) {
        super(username, email, firstName, lastName, password);
        this.age = age;
        this.phoneNumber = phoneNumber;
        this.trainersIds = trainersIds;
        this.trainings = trainings;
        this.lastTraining = lastTraining;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String[] getTrainersIds() {
        return trainersIds;
    }

    public void setTrainersIds(String[] trainersIds) {
        this.trainersIds = trainersIds;
    }

    public String[] getTrainings() {
        return trainings;
    }

    public void setTrainings(String[] trainings) {
        this.trainings = trainings;
    }

    public LocalDateTime getLastTraining() {
        return lastTraining;
    }

    public void setLastTraining(LocalDateTime lastTraining) {
        this.lastTraining = lastTraining;
    }

    @Override
    public String toString() {
        return "User{" +
                "age=" + age +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", trainersIds=" + Arrays.toString(trainersIds) +
                ", trainings=" + Arrays.toString(trainings) +
                ", lastTraining=" + lastTraining +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
