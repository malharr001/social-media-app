package com.socialmedia.social_media_app;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class SignupController {

    private final UserRepository userRepository;

    // Constructor injection of UserRepository
    public SignupController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Show the signup form (GET request)
    @GetMapping("/signup")
    public String signupForm() {
        return "signup"; // loads signup.html
    }

    // Handle form submission (POST request)
    @PostMapping("/signup")
    public String signupSubmit(@RequestParam String username,
                               @RequestParam String email,
                               @RequestParam String password) {
        // Create a new user and save to DB
        User user = new User(username, email, password);
        userRepository.save(user);

        // Redirect to login page after signup
        return "redirect:/login";
    }
}
