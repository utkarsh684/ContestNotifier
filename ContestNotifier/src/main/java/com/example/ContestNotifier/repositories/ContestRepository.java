package com.example.ContestNotifier.repositories;

import com.example.ContestNotifier.models.Contest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ContestRepository extends JpaRepository<Contest,Long> {
    List<Contest> findByStartTimeBetween(LocalDateTime start, LocalDateTime end);
    boolean existsByNameAndStartTime(String name, LocalDateTime startTime);
    boolean existsBySiteAndNameAndStartTime(String site, String name, LocalDateTime startTime);
}
