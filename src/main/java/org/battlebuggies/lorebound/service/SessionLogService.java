package org.battlebuggies.lorebound.service;

import org.battlebuggies.lorebound.model.Campaign;
import org.battlebuggies.lorebound.model.SessionLog;
import org.battlebuggies.lorebound.repository.CampaignRepository;
import org.battlebuggies.lorebound.repository.SessionLogRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class SessionLogService {

    private final SessionLogRepository sessionLogRepository;
    private final CampaignRepository campaignRepository;

    public SessionLogService(SessionLogRepository sessionLogRepository, CampaignRepository campaignRepository) {
        this.sessionLogRepository = sessionLogRepository;
        this.campaignRepository = campaignRepository;
    }

    public SessionLog createSessionLog(int campaignId, String title, String body) {

        Campaign campaign = campaignRepository.findById(campaignId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Campaign not found"));

        // Date is populated automatically
        SessionLog sessionLog = new SessionLog(title, body, campaign);

        return sessionLogRepository.save(sessionLog);
    }

    public List<SessionLog> getAllSessionLogsFromCampaignId(int campaingId) {
        return sessionLogRepository.findByCampaignId(campaingId);
    }

    public SessionLog updateSessionLog(int logId, String title, String body) {
        SessionLog sessionLog = sessionLogRepository.findById(logId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Session Log not found"));

        sessionLog.setTitle(title);
        sessionLog.setBody(body);

        return sessionLogRepository.save(sessionLog);
    }

    public void deleteSessionLog(int logId) {
        SessionLog sessionLog = sessionLogRepository.findById(logId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Session Log not found"));

        sessionLogRepository.delete(sessionLog);
    }
}