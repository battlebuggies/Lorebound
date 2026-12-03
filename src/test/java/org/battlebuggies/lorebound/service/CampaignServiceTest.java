package org.battlebuggies.lorebound.service;

import jakarta.persistence.EntityNotFoundException;
import org.battlebuggies.lorebound.model.Campaign;
import org.battlebuggies.lorebound.repository.CampaignRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CampaignServiceTest {
    @Mock
    CampaignRepository campaignRepository;

    @InjectMocks
    CampaignService campaignService;

    List<Campaign> campaigns;
    @BeforeEach
    void setup() {
        Campaign campaign1 = new Campaign(
                0,
                "Blood of the Ancients",
                "An ancient lineage holds the key to a forgotten civilization and its incredible power.",
                "/images/campaigns/blood-ancients.jpg"
        );


        Campaign campaign2 = new Campaign(
                1,
                "The Lost Expedition",
                "An expedition sent to explore the northern wilderness has vanished. Find out what happened to them.",
                "/images/campaigns/lost-expedition.jpg"
        );


        campaigns = java.util.List.of(campaign1, campaign2);
    }

    @Test
    void deleteCampaignById_ShouldDeleteCampaign_WhenIdExists() {

        Campaign campaign = campaigns.getFirst();
        when(campaignRepository.findById(campaign.getId())).thenReturn(Optional.of(campaign));

        campaignService.deleteCampaignById(campaign.getId());

        verify(campaignRepository).findById(campaign.getId());
        verify(campaignRepository).delete(campaign);
    }

    @Test
    void deleteCampaignById_ShouldThrow_WhenIdDoesNotExist() {

        int id = 99;

        when(campaignRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> campaignService.deleteCampaignById(id));

        verify(campaignRepository).findById(id);
        verify(campaignRepository, never()).delete(any(Campaign.class));
    }
}