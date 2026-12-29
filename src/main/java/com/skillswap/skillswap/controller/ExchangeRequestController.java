package com.skillswap.skillswap.controller;

import com.skillswap.skillswap.entity.ExchangeRequest;
import com.skillswap.skillswap.service.ExchangeRequestService;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/requests")
public class ExchangeRequestController {

    private final ExchangeRequestService requestService;

    public ExchangeRequestController(ExchangeRequestService requestService) {
        this.requestService = requestService;
    }

    @PostMapping("/send")
    public ExchangeRequest sendRequest(
            @RequestParam Long requesterId,
            @RequestParam Long receiverId,
            @RequestParam Long skillId) {

        return requestService.sendRequest(
                requesterId, receiverId, skillId);
    }

    @GetMapping("/received/{userId}")
    public List<ExchangeRequest> getReceivedRequests(
            @PathVariable Long userId) {

        return requestService.getReceivedRequests(userId);
    }

    @GetMapping("/sent/{userId}")
    public List<ExchangeRequest> getSentRequests(
            @PathVariable Long userId) {

        return requestService.getSentRequests(userId);
    }

    @PutMapping("/{requestId}/accept")
    public ExchangeRequest acceptRequest(@PathVariable Long requestId) {
        return requestService.updateRequestStatus(requestId, "ACCEPTED");
    }

    @PutMapping("/{requestId}/reject")
    public ExchangeRequest rejectRequest(@PathVariable Long requestId) {
        return requestService.updateRequestStatus(requestId, "REJECTED");
    }
    @PutMapping("/{requestId}/complete")
public ExchangeRequest completeRequest(
        @PathVariable Long requestId) {

    return requestService.completeRequest(requestId);
}
}