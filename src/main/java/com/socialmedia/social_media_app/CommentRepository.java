package com.socialmedia.social_media_app;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    // ✅ Fetch all comments for a specific post
    List<Comment> findByPost(Post post);
}
