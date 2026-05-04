/*
package com.vdatthai.cloudopsissueflow;

import com.vdatthai.cloudopsissueflow.entity.AppUser;
import com.vdatthai.cloudopsissueflow.entity.Team;
import com.vdatthai.cloudopsissueflow.repository.AppUserRepository;
import com.vdatthai.cloudopsissueflow.repository.TeamRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final AppUserRepository appUserRepository;
    private final TeamRepository teamRepository;

    public DataSeeder(AppUserRepository appUserRepository, TeamRepository teamRepository) {
        this.appUserRepository = appUserRepository;
        this.teamRepository = teamRepository;
    }

    @Override
    public void run(String... args) {
        if (appUserRepository.count() == 0) {
            AppUser kevin = new AppUser();
            kevin.setName("Kevin Nguyen");
            kevin.setEmail("kevin@example.com");
            kevin.setRole("ENGINEER");
            appUserRepository.save(kevin);

            AppUser alex = new AppUser();
            alex.setName("Alex Chen");
            alex.setEmail("alex@example.com");
            alex.setRole("SRE");
            appUserRepository.save(alex);
        }

        if (teamRepository.count() == 0) {
            Team platformTeam = new Team();
            platformTeam.setName("Platform Team");
            platformTeam.setDescription("Handles backend infrastructure and deployment systems.");
            teamRepository.save(platformTeam);

            Team paymentsTeam = new Team();
            paymentsTeam.setName("Payments Team");
            paymentsTeam.setDescription("Handles payment services and checkout systems.");
            teamRepository.save(paymentsTeam);
        }
    }
}*/
