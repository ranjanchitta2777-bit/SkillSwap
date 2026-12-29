package com.skillswap.skillswap.service;

import com.skillswap.skillswap.entity.*;
import com.skillswap.skillswap.repository.*;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ExchangeRequestService {

    private final ExchangeRequestRepository requestRepository;
    private final UserRepository userRepository;
    private final SkillRepository skillRepository;

    public ExchangeRequestService(
            ExchangeRequestRepository requestRepository,
            UserRepository userRepository,
            SkillRepository skillRepository) {

        this.requestRepository = requestRepository;
        this.userRepository = userRepository;
        this.skillRepository = skillRepository;
    }

    public ExchangeRequest sendRequest(
            Long requesterId, Long receiverId, Long skillId) {

        User requester = userRepository.findById(requesterId).orElseThrow();
        User receiver = userRepository.findById(receiverId).orElseThrow();
        Skill skill = skillRepository.findById(skillId).orElseThrow();

        ExchangeRequest request = new ExchangeRequest();

        request.setRequester(requester);
        request.setReceiver(receiver);
        request.setSkill(skill);
        request.setStatus("PENDING");

        return requestRepository.save(request);
    }

    public List<ExchangeRequest> getReceivedRequests(Long userId) {
        return requestRepository.findByReceiverId(userId);
    }

    public List<ExchangeRequest> getSentRequests(Long userId) {
        return requestRepository.findByRequesterId(userId);
    }

    public ExchangeRequest updateRequestStatus(Long requestId, String status) {
        ExchangeRequest request = requestRepository.findById(requestId)
                .orElseThrow();

        request.setStatus(status);

        return requestRepository.save(request);
    }
    public ExchangeRequest completeRequest(Long requestId) {

    ExchangeRequest request = requestRepository.findById(requestId)
            .orElseThrow();

    request.setStatus("COMPLETED");

    return requestRepository.save(request);
}
}