package com.stackroute.Itcchat.controller;

import com.stackroute.Itcchat.model.ChatResponse;
import com.stackroute.Itcchat.service.UserService;
import io.jsonwebtoken.JwtBuilder;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
// add imports for ResponseEntity, PostMapping, RequestBody, etc.
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.stackroute.Itcchat.model.User;

@RestController
public class UserController {
    // This class will handle user-related requests
    // You can define endpoints for user registration, login, etc.

    @Autowired
    UserService userService;
    // Example endpoint for user registration
     @PostMapping("/register")
     public ResponseEntity<User> registerUser(@RequestBody User user) {

         // need try and catch , if user alread exist then response code should be 409
            try {
                // Logic to register user
                // Use service method to register user
                User obj = userService.registerUser(user.getUsername(), user.getPassword());
                return ResponseEntity.ok(user); // 200 OK
            } catch (Exception e) {
                // Handle exception for user already exists
                return ResponseEntity.status(409).body(null); // 409 Conflict
            }

     }


 // post endpoint for login which gets User detail and generate token if it is valid

    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@RequestBody User user,HttpSession session) {
        // Logic to authenticate user
        // If authentication is successful, generate a token
        // use service method

        if (userService.authenticateUser(user.getUsername(), user.getPassword())) {
            String token = generateToken(user.getUsername(), user.getPassword());
            session.setAttribute("loggedIn","true");

            return ResponseEntity.ok(token);
        } else {
            session.setAttribute("loggedIn","false");

            return ResponseEntity.status(401).body("Invalid credentials");
        }
    }



    // need generateToken method which uses jwt and get the username and password and returns token

    public String generateToken(String username, String password ) {
        JwtBuilder jwtBuilder = io.jsonwebtoken.Jwts.builder()
                .setSubject(username)
                .claim("password", password)
                .signWith(io.jsonwebtoken.SignatureAlgorithm.HS256, "itckey"); // Use a secure key in production
        // Logic to generate JWT token
        // This is a placeholder; actual implementation will depend on your JWT library
         return jwtBuilder.compact();
    }

    // end point for chat which uses service class method to interact with hugging face inference API
     @PostMapping("/chat")
     public ResponseEntity<?> chatWithUser(@RequestBody String userPrompt,HttpSession session) {
        String status= session.getAttribute("loggedIn").toString();
        if (status.equals("false")) {
            return ResponseEntity.status(401).body("Unauthorized access. Please log in.");
        }
            else
            {
                ChatResponse response = userService.getResponse(userPrompt);
                return ResponseEntity.ok(response);
            }
     }

}
