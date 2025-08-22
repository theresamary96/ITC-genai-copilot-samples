package com.stackroute.Itcchat;

import com.stackroute.Itcchat.model.User;
import com.stackroute.Itcchat.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
//build test cases for UserController both positive and negative instances

public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Mock
    UserService userService;
    @Mock
    private User user;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testRegisterUserSuccess() throws Exception {
        // Mock the userService to return a User object when registerUser is called
        when(userService.registerUser("testuser", "testpassword")).thenReturn(new User("testuser", "testpassword"));

        // Perform the POST request to /register with valid user data
        mockMvc.perform(post("/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"testuser\", \"password\":\"testpassword\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("testuser"));
    }
    @Test
    public void testRegisterUserConflict() throws Exception {
        // Mock the userService to throw UserAlreadyExistException when registerUser is called
        when(userService.registerUser("existinguser", "testpassword"))
                .thenThrow(new RuntimeException("User already exists"));

        // Perform the POST request to /register with a username that already exists
        mockMvc.perform(post("/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"existinguser\", \"password\":\"testpassword\"}"))
                .andExpect(status().isConflict());
    }
}