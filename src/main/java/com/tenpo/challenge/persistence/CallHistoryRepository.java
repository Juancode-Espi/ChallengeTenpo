package com.tenpo.challenge.persistence;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CallHistoryRepository extends JpaRepository<CallHistoryEntity, Long> {
    Page<CallHistoryEntity> findAllByOrderByCreatedAtDesc(Pageable pageable);
}