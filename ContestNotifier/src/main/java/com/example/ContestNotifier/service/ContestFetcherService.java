package com.example.ContestNotifier.service;

import com.example.ContestNotifier.models.Contest;
import com.example.ContestNotifier.repositories.ContestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.*;

@Service
public class ContestFetcherService {
    @Autowired
    private ContestRepository contestRepository;

    @Autowired
    private final RestTemplate restTemplate = new RestTemplate();

    public void fetchAllContests(){
        String url="https://codeforces.com/api/contest.list?gym=false";
        Map<String,Object> response = restTemplate.getForObject(url,Map.class);

        if(response!=null && "OK".equals(response.get("status"))){
            List<Map<String, Object>> contests = (List<Map<String, Object>>)response.get("result");
            int count=0;
            for(Map<String, Object> contestData:contests){
                if("BEFORE".equals(contestData.get("phase"))){
                    String name = (String)contestData.get("name");
                    int startTimeSeconds = (int) contestData.get("startTimeSeconds");

                    LocalDateTime startTime = LocalDateTime.ofEpochSecond(
                            startTimeSeconds, 0, ZoneOffset.UTC
                    );
                    Contest contest=new Contest();
                    contest.setSite("Codeforces");
                    contest.setStartTime(startTime);
                    contest.setName(name);
                    contest.setUrl("https://codeforces.com/contests");

                    if (!contestRepository.existsBySiteAndNameAndStartTime(
                            contest.getSite(),
                            contest.getName(),
                            contest.getStartTime()
                    )) {
                        contestRepository.save(contest);
                        count++;
                        if (count >= 5) break;
                    }

                }
            }
        }
    }

    @Scheduled(cron = "0 * * * * *")
    public void fetchContestsScheduled() {
        fetchAllContests();
    }

}
