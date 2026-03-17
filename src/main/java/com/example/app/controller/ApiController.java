package com.example.app.controller;

import com.example.app.model.Machine;
import com.example.app.model.Role;
import com.example.app.model.User;
import com.example.app.repository.MachineRepository;
import com.example.app.repository.RoleRepository;
import com.example.app.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApiController {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final MachineRepository machineRepository;

    public ApiController(UserRepository userRepository, RoleRepository roleRepository, MachineRepository machineRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.machineRepository = machineRepository;
    }

    @GetMapping("/users")
    public List<User> users() { return userRepository.findAll(); }

    @GetMapping("/users/{id}")
    public ResponseEntity<User> user(@PathVariable Long id) {
        return userRepository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/users")
    public User addUser(@RequestBody User user) {
        // TODO: hash passwords, validation
        return userRepository.save(user);
    }

    @GetMapping("/roles")
    public List<Role> roles() { return roleRepository.findAll(); }

    @GetMapping("/machines")
    public List<Machine> machines() { return machineRepository.findAll(); }

    @GetMapping("/plants")
    public List<String> plants() { return List.of("Plant A","Plant B","Plant C"); }

    @GetMapping("/products")
    public List<String> products() {
        return List.of("Insulin API","Vaccine Buffer","Plasma Fraction","mRNA Lipid NP","Enzyme Purification","Monoclonal Ab");
    }

    @GetMapping("/status")
    public Map<String,Object> status() {
        return Map.of(
          "apiServer","OK",
          "database","PostgreSQL",
          "uptime","healthy"
        );
    }
}