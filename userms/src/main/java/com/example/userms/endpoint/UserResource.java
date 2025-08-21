package com.example.userms.endpoint;

import com.example.userms.domain.User;
import com.example.userms.repo.UserRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Optional;

@RestController
public class UserResource {
    private static final Logger LOGGER = LoggerFactory.getLogger(UserResource.class);

    @Autowired
    private UserRepo userRepo;

    @GetMapping("/users")
    public List<User> getAllUsers() {
        LOGGER.info("fetching all users from database");
        return userRepo.findAll();
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<User> getSingleUser(@PathVariable Integer id) {
        LOGGER.info("fetching single user with id: {}", id);

        Optional<User> userFound = userRepo.findById(id);
        if (userFound.isPresent()) {
            LOGGER.info("user found");
            return ResponseEntity.ok(userFound.get());
        }

        LOGGER.error("User not found: {}", id);
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/users")
    public ResponseEntity<User> addUser(@RequestBody User user) throws URISyntaxException {
        LOGGER.info("saving user");
        user.setId(null);
        User savedUser = userRepo.save(user);

        return ResponseEntity.created(new URI(savedUser.getId().toString())).body(savedUser);
    }




    @GetMapping("/hello")
    public String getHello() {
        System.out.println("****************");
        return "Hello World!";
    }
}
