package org.battlebuggies.lorebound.service;

import jakarta.persistence.EntityNotFoundException;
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

    public Campaign updateCampaign(CampaignDTO updatedCampaign, int id) {
        Campaign existing = campaignRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Could not find the following campaign"));
        existing.setTitle(updatedCampaign.title());
        existing.setDescription(updatedCampaign.description());
        existing.setBannerPath(updatedCampaign.bannerPath());

        return campaignRepository.save(existing);
    }


}

