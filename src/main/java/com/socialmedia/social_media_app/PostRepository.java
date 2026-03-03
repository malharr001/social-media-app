package com.socialmedia.social_media_app;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {
    // ✅ Custom method to fetch posts in descending order by ID (newest first)
    List<Post> findAllByOrderByIdDesc();
}
