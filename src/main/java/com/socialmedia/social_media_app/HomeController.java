package com.socialmedia.social_media_app;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDateTime;
import java.util.List;

@Controller
public class HomeController {

    @GetMapping({"/", "/home"})
    public String home(Model model) {
        model.addAttribute("username", "Friend");
        model.addAttribute("now", LocalDateTime.now());
        model.addAttribute("announcements", List.of(
                "Welcome to your Spring Boot app! 🎉",
                "This is the Home page powered by Thymeleaf.",
                "Next up: posts & login pages."
        ));
        return "home";
    }
}
