package org.battlebuggies.lorebound.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.battlebuggies.lorebound.dto.CampaignDTO;
import org.battlebuggies.lorebound.model.Campaign;
import org.battlebuggies.lorebound.repository.CampaignRepository;
import org.springframework.stereotype.Service;

@Service
public class CampaignService {


    private final CampaignRepository campaignRepository;

    public CampaignService(CampaignRepository campaignRepository) {
        this.campaignRepository = campaignRepository;
    }

    public Campaign getSingleCampaign(int id) {
        return campaignRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Could not find Campaign"));
    }

    @Transactional
    public Campaign updateCampaign(CampaignDTO updatedCampaign, int id) {
        if (updatedCampaign.title() == null || updatedCampaign.title().isBlank()) {
            throw new IllegalArgumentException("You need to have a title to update your campaign");
        }
            Campaign existing = campaignRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Could not find the following campaign"));
            existing.setTitle(updatedCampaign.title());
            existing.setDescription(updatedCampaign.description());
            existing.setBannerPath(updatedCampaign.bannerPath());

            return campaignRepository.save(existing);
        }


}


