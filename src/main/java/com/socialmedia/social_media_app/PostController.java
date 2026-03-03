package com.socialmedia.social_media_app;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import jakarta.servlet.http.HttpSession;

@Controller
public class PostController {

    private final PostRepository postRepository;
    private final LikeRepository likeRepository;
    private final CommentRepository commentRepository;

    public PostController(PostRepository postRepository,
                          LikeRepository likeRepository,
                          CommentRepository commentRepository) {
        this.postRepository = postRepository;
        this.likeRepository = likeRepository;
        this.commentRepository = commentRepository;
    }

    // Show posts + logged-in user name
    @GetMapping("/posts")
    public String showPosts(Model model, HttpSession session) {
        // Fetch posts newest-first
        List<Post> posts = postRepository.findAllByOrderByIdDesc();
        model.addAttribute("posts", posts);

        // Logged-in user info
        User loggedInUser = (User) session.getAttribute("loggedInUser");
        if (loggedInUser != null) {
            model.addAttribute("username", loggedInUser.getUsername());
        }

        return "posts"; // loads posts.html
    }

    // Add a new post (only if logged in)
    @PostMapping("/posts")
    public String addPost(@RequestParam("content") String content,
                          HttpSession session) {
        User loggedInUser = (User) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return "redirect:/login"; // must login first
        }

        Post newPost = new Post(content, loggedInUser);
        postRepository.save(newPost);

        return "redirect:/posts";
    }

    // ✅ Like a post
    @PostMapping("/posts/{postId}/like")
    public String likePost(@PathVariable Long postId, HttpSession session) {
        User loggedInUser = (User) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return "redirect:/login"; // must login first
        }

        Post post = postRepository.findById(postId).orElse(null);
        if (post == null) {
            return "redirect:/posts"; // post not found
        }

        // Prevent duplicate likes
        if (!likeRepository.existsByUserAndPost(loggedInUser, post)) {
            likeRepository.save(new Like(loggedInUser, post));
        }

        return "redirect:/posts";
    }

    // ✅ Add a comment
    @PostMapping("/posts/{postId}/comment")
    public String addComment(@PathVariable Long postId,
                             @RequestParam("content") String content,
                             HttpSession session) {
        User loggedInUser = (User) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return "redirect:/login"; // must login first
        }

        Post post = postRepository.findById(postId).orElse(null);
        if (post == null) {
            return "redirect:/posts"; // post not found
        }

        Comment comment = new Comment(content, loggedInUser, post);
        commentRepository.save(comment);

        return "redirect:/posts";
    }
}
