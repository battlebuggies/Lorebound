package org.battlebuggies.lorebound.repository;

import org.battlebuggies.lorebound.dto.CampaignDTO;
import org.battlebuggies.lorebound.model.Campaign;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CampaignRepository extends JpaRepository<Campaign, Integer> {

    Optional<Campaign> findByTitle(String title);

}
