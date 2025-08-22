package com.stackroute.Itcchat.service;

import com.stackroute.Itcchat.exception.UserAlreadyExistException;
import com.stackroute.Itcchat.model.ChatResponse;
import com.stackroute.Itcchat.model.User;
import com.stackroute.Itcchat.repository.UserRepo;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

// provide serviceimplemnation for user service interface
@Service
public class UserServiceImpl implements UserService {

    private final UserRepo userRepo;

    public UserServiceImpl(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public User registerUser(String username, String password) throws UserAlreadyExistException {
        // check for username if it exist then throw useralreadyexistexception

        if (username == null || password == null) {
            throw new IllegalArgumentException("User already exists");

        }

        if (userRepo.findByUsername(username) != null) {
            throw new UserAlreadyExistException("Username and password cannot be null");
        }
        User user = new User(username, password);
        return userRepo.save(user);
    }

    @Override
    public boolean authenticateUser(String username, String password) {

        // check for username if it exist then throw useralreadyexistexception


        if (username == null || password == null) {
            throw new IllegalArgumentException("Username and password cannot be null");
        }
        User user = userRepo.findByUsernameAndPassword(username, password);
        return user != null;
    }


    public boolean userExists(String username) {
        return userRepo.findByUsername(username) != null;
    }

    // build resttemplate to interact with hugging face inference
    // below are the curl command for which we need resttemplate code
    // will provide hugging face token

    // curl https://router.huggingface.co/v1/chat/completions \
    //    -H "Authorization: Bearer $HF_TOKEN" \
    //    -H 'Content-Type: application/json' \
    //    -d '{
    //        "messages": [
    //            {
    //                "role": "user",
    //                "content": "How many G in huggingface?"
    //            }
    //        ],
    //        "model": "deepseek-ai/DeepSeek-V3-0324",
    //        "stream": false
    //    }

    public ChatResponse getResponse(String userPrompt) {
        RestTemplate restTemplate = new RestTemplate();


        String url = "https://router.huggingface.co/v1/chat/completions";
        String hfToken = "<<YOur hugging face token>>";

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", "deepseek-ai/DeepSeek-V3-0324");
        requestBody.put("stream", false);

        Map<String, String> message = new HashMap<>();
        message.put("role", "user");
        message.put("content", userPrompt);

        requestBody.put("messages", new Object[]{message});

        // Set headers
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + hfToken);
        headers.setContentType(MediaType.APPLICATION_JSON);

        // Create the HTTP entity
        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

        // Make the POST request
        return restTemplate.postForObject(url, entity, ChatResponse.class);
    }
}
