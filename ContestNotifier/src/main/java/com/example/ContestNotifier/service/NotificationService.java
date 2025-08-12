package com.example.ContestNotifier.service;

import com.example.ContestNotifier.models.Contest;
import com.example.ContestNotifier.models.User;
import com.example.ContestNotifier.repositories.ContestRepository;
import com.example.ContestNotifier.repositories.UserRepository;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class NotificationService {

    @Autowired
    private ContestRepository contestRepository;

    @Autowired
    private EmailService emailService;

    @Autowired
    private UserRepository userRepository;

    @Scheduled(cron = "0 * * * * *")
    public void sendDailyNotifications() throws MessagingException {
        LocalDate today = LocalDate.now();
        LocalDate tomorrow = today.plusDays(1);

        LocalDateTime start = today.atStartOfDay();
        LocalDateTime end = tomorrow.plusDays(10).atStartOfDay();

        List<Contest> contests = contestRepository.findByStartTimeBetween(start, end);

        if (contests.isEmpty()) {
            System.out.println("No contest today or tomorrow");
            return;
        }

        StringBuilder sb = new StringBuilder("<h2>Upcoming Coding Contests</h2><ul>");

        for (Contest c : contests) {
            sb.append("<li>")
                    .append("<strong>").append(c.getSite()).append("</strong>: ")
                    .append(c.getName()).append(" - ")
                    .append(c.getStartTime()).append("<br>")
                    .append("<a href='").append(c.getUrl()).append("'>Join</a>")
                    .append("</li>");
        }
        sb.append("</ul>");

        List<User> users = userRepository.findAll();
        for (User user : users) {
            emailService.sendEmail(user.getEmail(), "Upcoming Coding Contests", sb.toString());
        }
    }
}
