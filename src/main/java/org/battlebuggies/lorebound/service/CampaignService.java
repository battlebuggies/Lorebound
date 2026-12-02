package org.battlebuggies.lorebound.service;


import jakarta.persistence.EntityNotFoundException;
import org.battlebuggies.lorebound.model.Campaign;
import org.battlebuggies.lorebound.repository.CampaignRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class CampaignService {

    private final CampaignRepository campaignRepository;

    public CampaignService(CampaignRepository campaignRepository) {
        this.campaignRepository = campaignRepository;
    }
    public List<Campaign> getAllCampaigns() {
        return campaignRepository.findAll();
    }

    public Optional<Campaign> getCampaignById(int id) {
        return campaignRepository.findById(id);
    }


    public void deleteCampaignById(int id) {
        Campaign campaign = campaignRepository.findById(id)
                .orElseThrow
                        (() -> new EntityNotFoundException("Campaign with id: " + id + " was not found"));

        campaignRepository.delete(campaign);
    }
}