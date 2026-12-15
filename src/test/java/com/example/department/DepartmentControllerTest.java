package com.example.department;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest
class DepartmentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getByName_isCaseInsensitive() throws Exception {
        mockMvc.perform(get("/api/departments/IT"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.location").value("Bengaluru"));
    }

    @Test
    void getByName_unknownDepartment_returns404() throws Exception {
        mockMvc.perform(get("/api/departments/unknown"))
                .andExpect(status().isNotFound());
    }
}
