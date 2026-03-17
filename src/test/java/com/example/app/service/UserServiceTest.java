package com.example.app.service;

import com.example.app.model.User;
import com.example.app.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock private UserRepository userRepository;
    @InjectMocks private UserService userService;

    @Test
    void findByEmailReturnsUser() {
        User u = new User();
        u.setEmail("plant@pharma.com");
        given(userRepository.findByEmail("plant@pharma.com")).willReturn(Optional.of(u));
        Optional<User> result = userService.findByEmail("plant@pharma.com");
        assertThat(result).isPresent();
        assertThat(result.get().getEmail()).isEqualTo("plant@pharma.com");
        then(userRepository).should().findByEmail("plant@pharma.com");
    }

    @Test
    void saveUserPersists() {
        User u = new User();
        u.setEmail("x@y.com");
        given(userRepository.save(u)).willReturn(u);
        User result = userService.save(u);
        assertThat(result).isSameAs(u);
        then(userRepository).should().save(u);
    }
}