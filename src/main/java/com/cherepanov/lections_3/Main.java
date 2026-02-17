package com.cherepanov.lections_3;

import com.cherepanov.lections_3.incapsulation.BankAccount;
import com.cherepanov.lections_3.inheritance.Role;
import com.cherepanov.lections_3.inheritance.Trainer;
import com.cherepanov.lections_3.inheritance.User;
import com.cherepanov.lections_3.inheritance.services.RoleDao;
import com.cherepanov.lections_3.inheritance.services.TrainerDao;
import com.cherepanov.lections_3.inheritance.services.UserDao;
import com.cherepanov.lections_3.polymorphism.Animal;
import com.cherepanov.lections_3.polymorphism.Cat;
import com.cherepanov.lections_3.polymorphism.Cow;
import com.cherepanov.lections_3.polymorphism.Dog;

import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {
        String[] trainings = new String[5];

        Trainer trainer1 = new Trainer("traienr_1", "trainer_1", "first", "last", "pass123", trainings);
        Trainer trainer2 = new Trainer("traienr_2", "trainer_2", "first", "last", "pass123", trainings);
        Trainer trainer3 = new Trainer("traienr_3", "trainer_3", "first", "last", "pass123", trainings);

        String[] trainersIdsList1 = new String[5];
        String[] trainersIdsList2 = new String[5];
        String[] trainersIdsList3 = new String[5];


        User user1 = new User("user_1", "user_1", "first", "last", "pass123", 21,
                "123456789", trainersIdsList1, trainings, LocalDateTime.now());
        User user2 = new User("user_2", "user_2", "first", "last", "pass123", 21,
                "123456789", trainersIdsList2, trainings, LocalDateTime.now());
        User user3 = new User("user_3", "user_3", "first", "last", "pass123", 21,
                "123456789", trainersIdsList3, trainings, LocalDateTime.now());
        User user4 = new User("user_4", "user_4", "first", "last", "pass123", 21,
                "123456789", trainersIdsList1, trainings, LocalDateTime.now());
        User user5 = new User("user_5", "user_5", "first", "last", "pass123", 21,
                "123456789", trainersIdsList2, trainings, LocalDateTime.now());
        User user6 = new User("user_6", "user_6", "first", "last", "pass123", 21,
                "123456789", trainersIdsList3, trainings, LocalDateTime.now());

        User[] users = new User[]{user1, user2, user3, user4, user5, user6};
        Trainer[] trainers = new Trainer[]{trainer1, trainer2, trainer3};

        Role[] roles = new Role[] {user1, trainer1, user2, trainer3, user3, user4};

        for (Role role : roles) {
            System.out.println(role);
        }

        RoleDao trainerDao = new TrainerDao(trainers);
        RoleDao userDao = new UserDao(users);

        trainerDao.changePassword("eamil", "pass", "newPass");
//        userDao.changePassword("eamil", "pass", "newPass");

        Animal cat1 = new Cat();
        Animal cow1 = new Cow();
        Animal dog1 = new Dog();
        Animal dog2 = new Dog();
        Animal cat2 = new Cat();

        Animal[] animals = new Animal[]{cat1, cow1, dog1, dog2, cat2};

        for (Animal animal : animals) {
            animal.makeSound();
        }

        BankAccount bankAccount = new BankAccount();
    }
}
