package com.example.app.config;

import com.example.app.model.Machine;
import com.example.app.model.Role;
import com.example.app.model.User;
import com.example.app.repository.MachineRepository;
import com.example.app.repository.RoleRepository;
import com.example.app.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;
import java.util.Set;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner init(UserRepository userRepository,
                                  RoleRepository roleRepository,
                                  MachineRepository machineRepository) {
        return args -> {
            Role plantRole = roleRepository.save(new Role("plant", "Plant Operator", "#00e5a0", "rgba(0,229,160,0.12)", Set.of("overview","machines","maintenance")));
            Role managerRole = roleRepository.save(new Role("manager", "Plant Manager", "#00c8ff", "rgba(0,200,255,0.12)", Set.of("overview","machines","maintenance","analytics")));
            Role headRole = roleRepository.save(new Role("head", "Head of Ops", "#ffd600", "rgba(255,214,0,0.12)", Set.of("overview","machines","maintenance","analytics","reports")));
            Role adminRole = roleRepository.save(new Role("admin", "System Admin", "#ff3b5c", "rgba(255,59,92,0.12)", Set.of("overview","machines","maintenance","analytics","reports","admin")));

            userRepository.saveAll(List.of(
                new User("plant@pharma.com","plant123","plant","Ravi","Plant A","RK","Operations", Set.of(plantRole)),
                new User("manager@pharma.com","manager123","manager","Ranga Reddy","All","PS","Production", Set.of(managerRole)),
                new User("head@pharma.com","head123","head","Bharat Reddy","HQ","AM","Engineering", Set.of(headRole)),
                new User("admin@pharma.com","admin123","admin","Admin User","System","AU","IT", Set.of(adminRole))
            ));

            machineRepository.saveAll(List.of(
                new Machine("CF-001","Centrifuge Alpha","Plant A","MTD 48","250Kg",2019,"32"),
                new Machine("CF-002","Centrifuge Beta","Plant A","BL 48","300kg",2020,"44"),
                new Machine("CF-003","Centrifuge Gamma","Plant B","MTD 60","500Kg",2018,"01"),
                new Machine("CF-004","Centrifuge Delta","Plant B","MTD 48","250Kg",2021,"45"),
                new Machine("CF-005","Centrifuge Epsilon","Plant C","BL 60","600kg",2020,"55"),
                new Machine("CF-006","Centrifuge Zeta","Plant C","BD 60","700kg",2022,"12")
            ));
        };
    }
}