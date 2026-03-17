package com.example.app.config;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class SecurityConfigTest {

    @Autowired private MockMvc mvc;

    @Test
    void apiStatusUnsecured() throws Exception {
        mvc.perform(get("/api/status")).andExpect(status().isOk());
    }

    @Test
    void oauthLoginRouteAvailable() throws Exception {
        mvc.perform(get("/oauth/login")).andExpect(status().is3xxRedirection());
    }
}