package com.stackroute.Itcchat.service;

import com.stackroute.Itcchat.exception.UserAlreadyExistException;
import com.stackroute.Itcchat.model.ChatResponse;
import com.stackroute.Itcchat.model.User;

public interface UserService {
    // Method to register a new user
    User registerUser(String username, String password) throws UserAlreadyExistException;

    // Method to authenticate a user
    boolean authenticateUser(String username, String password);

    ChatResponse getResponse(String prompt);
    // Method to check if a user exists by username

}
