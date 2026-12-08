package org.battlebuggies.lorebound.repository;

import org.battlebuggies.lorebound.model.SessionLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SessionLogRepository
        extends JpaRepository<SessionLog, Integer> {
}