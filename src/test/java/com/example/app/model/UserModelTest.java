package com.example.app.model;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class UserModelTest {
    @Test
    void gettersSetters() {
        User u = new User();
        u.setEmail("x");
        u.setName("n");
        assertThat(u.getEmail()).isEqualTo("x");
        assertThat(u.getName()).isEqualTo("n");
    }
}