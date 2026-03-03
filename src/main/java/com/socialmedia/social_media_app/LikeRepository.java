package com.socialmedia.social_media_app;

import org.springframework.data.jpa.repository.JpaRepository;

public interface LikeRepository extends JpaRepository<Like, Long> {
    long countByPost(Post post); // ✅ count likes for a post
    boolean existsByUserAndPost(User user, Post post); // ✅ check if user already liked
}
