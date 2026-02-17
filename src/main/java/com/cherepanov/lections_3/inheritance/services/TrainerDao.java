package com.cherepanov.lections_3.inheritance.services;

import com.cherepanov.lections_3.inheritance.Trainer;

public class TrainerDao extends RoleDao<Trainer> {

    public TrainerDao(Trainer[] roles) {
        super(roles);
    }

    public void getPayloadPerMonth(String trainerEmail) {
        System.out.printf("Payload for trainer %s per moth = 100", trainerEmail);
    }

    @Override
    public void changePassword(String email, String oldPassword, String newPassword) {
        System.out.println("Custom change password logic for trainer " + email);
    }
}
