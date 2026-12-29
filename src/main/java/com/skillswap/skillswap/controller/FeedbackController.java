package com.skillswap.skillswap.controller;

import com.skillswap.skillswap.entity.Feedback;
import com.skillswap.skillswap.service.FeedbackService;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {

    private final FeedbackService feedbackService;

    public FeedbackController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    @PostMapping("/add")
    public Feedback addFeedback(@RequestBody Feedback feedback) {
        return feedbackService.addFeedback(feedback);
    }

    @GetMapping("/{userId}")
    public List<Feedback> getFeedback(@PathVariable Long userId) {
        return feedbackService.getFeedback(userId);
    }
}