package com.kaaper11.medicalclinic.controller;

import com.kaaper11.medicalclinic.dto.UserDto;
import com.kaaper11.medicalclinic.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class UserControllerTest {
    @Autowired
    MockMvc mockMvc;
    @MockitoBean
    UserService userService;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAllUsers_dataCorrect_ReturnsAllUsers() throws Exception {
        // given
        UserDto userDto = new UserDto(1L, "email", "pass", "Ktos", "Kowal",
                "123");
        UserDto userDto1 = new UserDto(2L, "email1", "pass1", "Ktos1", "Kowal1",
                "1234");

        when(userService.getAllUsers(anyInt(), anyInt())).thenReturn(List.of(userDto, userDto1));

        // when i then
        mockMvc.perform(MockMvcRequestBuilders.get("/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].email").value("email"))
                .andExpect(jsonPath("$[0].password").value("pass"))
                .andExpect(jsonPath("$[0].firstName").value("Ktos"))
                .andExpect(jsonPath("$[0].lastName").value("Kowal"))
                .andExpect(jsonPath("$[0].phoneNumber").value("123"))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].email").value("email1"))
                .andExpect(jsonPath("$[1].password").value("pass1"))
                .andExpect(jsonPath("$[1].firstName").value("Ktos1"))
                .andExpect(jsonPath("$[1].lastName").value("Kowal1"))
                .andExpect(jsonPath("$[1].phoneNumber").value("1234"));
    }

    @Test
    void getUserById_dataCorrect_userReturned() throws Exception {
        // given
        UserDto userDto = new UserDto(1L, "email", "pass", "Ktos", "Kowal",
                "123");
        when(userService.getUserById(1L)).thenReturn(userDto);

        // when i then
        mockMvc.perform(MockMvcRequestBuilders.get("/users/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.email").value("email"))
                .andExpect(jsonPath("$.password").value("pass"))
                .andExpect(jsonPath("$.firstName").value("Ktos"))
                .andExpect(jsonPath("$.lastName").value("Kowal"))
                .andExpect(jsonPath("$.phoneNumber").value("123"));
    }
}
