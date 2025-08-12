package com.example.ContestNotifier.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(
        name = "contest",
        uniqueConstraints = @UniqueConstraint(columnNames = {"site", "name", "start_time"})
)
public class Contest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String site;
    private String name;
    private LocalDateTime startTime;
    private String url;

    public Contest(String site, String name, LocalDateTime startTime, String url) {
        this.site = site;
        this.name = name;
        this.startTime = startTime;
        this.url = url;
    }

}
