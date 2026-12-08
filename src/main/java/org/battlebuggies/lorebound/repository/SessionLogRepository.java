package org.battlebuggies.lorebound.repository;

import org.battlebuggies.lorebound.model.SessionLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SessionLogRepository
        extends JpaRepository<SessionLog, Integer> {

    List<SessionLog> findByCampaignId(int campaignId);
}