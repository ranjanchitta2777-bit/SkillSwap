package com.skillswap.skillswap.repository;

import com.skillswap.skillswap.entity.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FeedbackRepository
        extends JpaRepository<Feedback, Long> {

    List<Feedback> findByReviewedUserId(Long userId);
}