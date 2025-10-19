package com.bachir.gcm.integration;

import com.bachir.gcm.api.HelloController;
import com.bachir.gcm.config.SecurityConfig;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = HelloController.class)
@Import(SecurityConfig.class)
class HelloControllerMockMvcTest {

    @Autowired MockMvc mvc;

    @Test
    void helloReturnsJson() throws Exception {
        mvc.perform(get("/api/hello"))
                .andExpect(status().isOk())
                .andExpect(content().json("{\"message\":\"Hello, Gaming Center Backend!\"}"));
    }
}
