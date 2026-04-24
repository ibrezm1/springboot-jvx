package com.example.demo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
class DemoApplicationTests {

    @Autowired
    private WebApplicationContext context;

    private MockMvc mockMvc;

    @BeforeEach
    void setup() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context)
                .addFilters(context.getBean(MimeTypeFilter.class))
                .build();
    }

    @Test
    void contextLoads() {
    }

    @Test
    void testJvxMapping() throws Exception {
        mockMvc.perform(get("/custom/test.jvx"))
                .andExpect(status().isOk())
                .andExpect(header().string("Content-Type", "application/javascript"));
    }

    @Test
    void testNonJvxMapping() throws Exception {
        mockMvc.perform(get("/custom/missing.txt"))
                .andExpect(status().isNotFound());
    }
}
