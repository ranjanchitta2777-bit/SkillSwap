package com.skillswap.skillswap.service;

import com.skillswap.skillswap.entity.Feedback;
import com.skillswap.skillswap.repository.FeedbackRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;

    public FeedbackService(FeedbackRepository feedbackRepository) {
        this.feedbackRepository = feedbackRepository;
    }

    public Feedback addFeedback(Feedback feedback) {
        return feedbackRepository.save(feedback);
    }

    public List<Feedback> getFeedback(Long userId) {
        return feedbackRepository.findByReviewedUserId(userId);
    }
}