package com.skillswap.skillswap.repository;

import com.skillswap.skillswap.entity.ExchangeRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ExchangeRequestRepository
        extends JpaRepository<ExchangeRequest, Long> {

    List<ExchangeRequest> findByReceiverId(Long receiverId);

    List<ExchangeRequest> findByRequesterId(Long requesterId);
}