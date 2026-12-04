package org.battlebuggies.lorebound.service;


import jakarta.persistence.EntityNotFoundException;
import org.battlebuggies.lorebound.dto.CampaignDTO;
import org.battlebuggies.lorebound.model.Campaign;
import org.battlebuggies.lorebound.repository.CampaignRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
        if (!campaignRepository.existsById(id)) {
            throw new EntityNotFoundException("Campaign does with id: " + id + " was not found");
        }
        return campaignRepository.findById(id);
    }

    public Campaign createCampaign(CampaignDTO campaign) {
        if (campaign.title() == null || campaign.title().isBlank()) {
            throw new IllegalArgumentException("Campaign must have a name");
        }
        if (campaign.description() == null || campaign.description().isBlank()) {
            throw new IllegalArgumentException("Campaign must have a description");
        }
        if (campaignRepository.findByTitle(campaign.title()).isPresent()) {
            throw new IllegalArgumentException("Campaign title already taken! Try another one");
        }

        Campaign newCampaign = new Campaign(
                campaign.title(),
                campaign.description(),
                campaign.bannerPath()
        );

        return campaignRepository.save(newCampaign);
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


    public void deleteCampaignById(int id) {
        Campaign campaign = campaignRepository.findById(id)
                .orElseThrow
                        (() -> new EntityNotFoundException("Campaign with id: " + id + " was not found"));

        campaignRepository.delete(campaign);
    }

    public Optional<Campaign> getCampaignByTitle(String title) {
        return null;
    }
}