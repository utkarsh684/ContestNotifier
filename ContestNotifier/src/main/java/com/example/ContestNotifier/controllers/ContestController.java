package com.example.ContestNotifier.controllers;

import com.example.ContestNotifier.models.Contest;
import com.example.ContestNotifier.repositories.ContestRepository;
import com.example.ContestNotifier.service.ContestFetcherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/contests")
public class ContestController {
    @Autowired
    private ContestRepository contestRepository;

    @Autowired
    private ContestFetcherService contestFetcherService;

    @GetMapping("/all")
    public List<Contest> getAllContests() {
        List<Contest> contests =  contestRepository.findAll();
        return contests.stream()
                .distinct()
                .collect(Collectors.toList());
    }

    @GetMapping("/upcoming")
    public List<Contest> getUpcomingContests() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime tomorrow = now.plusDays(1);
        return contestRepository.findByStartTimeBetween(now, tomorrow);
    }

    @GetMapping("/me")
    public String getUserEmail(@AuthenticationPrincipal OAuth2User principal) {
        if (principal != null) {
            return "Logged in as: " + principal.getAttribute("email");
        } else {
            return "User not authenticated.";
        }
    }
}
