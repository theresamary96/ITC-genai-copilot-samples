package com.stackroute.Itcchat.repository;

import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends org.springframework.data.jpa.repository.JpaRepository<com.stackroute.Itcchat.model.User, String> {

    // Custom query to find user by username and password
    com.stackroute.Itcchat.model.User findByUsernameAndPassword(String username, String password);

    // Custom query to find user by username
    com.stackroute.Itcchat.model.User findByUsername(String username);
}
