package org.battlebuggies.lorebound.controller;

import org.battlebuggies.lorebound.dto.CreateSessionLogRequest;
import org.battlebuggies.lorebound.model.SessionLog;
import org.battlebuggies.lorebound.service.SessionLogService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
public class SessionLogController {

    private final SessionLogService sessionLogService;

    public SessionLogController(SessionLogService sessionLogService) {
        this.sessionLogService = sessionLogService;
    }

    @PostMapping("/create-log/{campaign_id}")
    public ResponseEntity<Integer> addSessionLog(@PathVariable("campaign_id") int campaignId, @RequestBody CreateSessionLogRequest request) {
        System.out.println("SESSION LOG CONTROLLER REACHED");
        System.out.println("Campaign ID: " + campaignId);
        SessionLog sessionLog = sessionLogService.createSessionLog(
                campaignId,
                request.title(),
                request.body()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(sessionLog.getId());
    }
}