package com.skillswap.skillswap.controller;

import com.skillswap.skillswap.entity.User;
import com.skillswap.skillswap.entity.Skill;
import com.skillswap.skillswap.entity.ExchangeRequest;

import com.skillswap.skillswap.repository.UserRepository;
import com.skillswap.skillswap.repository.SkillRepository;
import com.skillswap.skillswap.repository.ExchangeRequestRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final UserRepository userRepository;
    private final SkillRepository skillRepository;
    private final ExchangeRequestRepository requestRepository;

    public DashboardController(
            UserRepository userRepository,
            SkillRepository skillRepository,
            ExchangeRequestRepository requestRepository) {

        this.userRepository = userRepository;
        this.skillRepository = skillRepository;
        this.requestRepository = requestRepository;
    }

    @GetMapping("/{userId}")
    public Map<String, Object> getDashboard(@PathVariable Long userId) {

        User user = userRepository.findById(userId).orElseThrow();

        List<Skill> skills =
                skillRepository.findByUserId(userId);

        List<ExchangeRequest> sentRequests =
                requestRepository.findByRequesterId(userId);

        List<ExchangeRequest> receivedRequests =
                requestRepository.findByReceiverId(userId);

        return Map.of(
                "user", user,
                "skills", skills,
                "sentRequests", sentRequests,
                "receivedRequests", receivedRequests
        );
    }
}