package org.battlebuggies.lorebound.service;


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


    /**
     * Get Methods for various variables
     */
    public List<Campaign> getAllCampaigns() {
        return campaignRepository.findAll();
    }

    public Optional<Campaign> getCampaignById(int id) {
        return campaignRepository.findById(id);
    }

    public Optional<Campaign> getCampaignByTitle(String title) {
        return campaignRepository.findByTitle(title);
    }

    public Campaign createCampaign(Campaign campaign) {
        if (campaign.getTitle() == null || campaign.getTitle().isBlank()) {
            throw new IllegalArgumentException("Campaign must have a name");
        }
        if (campaign.getDescription() == null || campaign.getDescription().isBlank()) {
            throw new IllegalArgumentException("Campaign must have a description");
        }

        if (getCampaignByTitle(campaign.getTitle()).isPresent())
            throw new IllegalArgumentException("Campaign title already taken! Try another one");

        return campaignRepository.save(campaign);
    }
}