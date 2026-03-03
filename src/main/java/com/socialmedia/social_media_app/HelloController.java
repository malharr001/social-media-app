package com.socialmedia.social_media_app;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloController {

    @GetMapping("/hello")
    public String helloPage() {
        return "hello";  // This looks for hello.html in templates folder
    }
}
