package com.example.app.controller;

import com.example.app.model.Machine;
import com.example.app.model.Role;
import com.example.app.model.User;
import com.example.app.repository.MachineRepository;
import com.example.app.repository.RoleRepository;
import com.example.app.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import java.util.List;
import java.util.Optional;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ApiController.class)
class ApiControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockBean private UserRepository userRepository;
    @MockBean private RoleRepository roleRepository;
    @MockBean private MachineRepository machineRepository;

    @Test
    void getUsers() throws Exception {
        User u = new User();
        u.setId(1L);
        u.setEmail("plant@pharma.com");
        given(userRepository.findAll()).willReturn(List.of(u));
        mvc.perform(get("/api/users").accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].email").value("plant@pharma.com"));
    }

    @Test
    void getUserById() throws Exception {
        User u = new User();
        u.setId(1L);
        u.setEmail("manager@pharma.com");
        given(userRepository.findById(1L)).willReturn(Optional.of(u));
        mvc.perform(get("/api/users/1").accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.email").value("manager@pharma.com"));
    }

    @Test
    void getRoles() throws Exception {
        Role r = new Role();
        r.setKeyName("admin");
        given(roleRepository.findAll()).willReturn(List.of(r));
        mvc.perform(get("/api/roles").accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].keyName").value("admin"));
    }

    @Test
    void getMachines() throws Exception {
        Machine m = new Machine();
        m.setId("CF-001");
        given(machineRepository.findAll()).willReturn(List.of(m));
        mvc.perform(get("/api/machines").accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].id").value("CF-001"));
    }

    @Test
    void getPlants() throws Exception {
        mvc.perform(get("/api/plants").accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0]").value("Plant A"));
    }

    @Test
    void getProducts() throws Exception {
        mvc.perform(get("/api/products").accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0]").value("Insulin API"));
    }

    @Test
    void getStatus() throws Exception {
        mvc.perform(get("/api/status").accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.apiServer").value("OK"));
    }
}