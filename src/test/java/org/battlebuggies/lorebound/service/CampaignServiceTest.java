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

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CampaignServiceTest {

    @Mock
    CampaignRepository campaignRepository;
    @InjectMocks
    CampaignService campaignService;
    Campaign campaign;

    @BeforeEach
    void setup() {
        campaign = new Campaign();
        campaign.setTitle("Steampunk empire");
        campaign.setDescription("Test data somthin steampunky");
        campaign.setBannerPath("Https//:xxxxxxxx.com");
        campaign.setId(1);

    }

    @Test
    void getSingleCampaign_ShouldReturnSteampunkEmpire_whenGivenId1() {
    when(campaignRepository.findById(1)).thenReturn(Optional.of(campaign));

    Campaign result = campaignService.getSingleCampaign(1);

    assertEquals("Steampunk empire", result.getTitle());

    }


    @Test
    void getSingleCampaign_ShouldThrow_whenIdDoesNotExist() {
        when(campaignRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> campaignService.getSingleCampaign(99));
    }

    @Test
    void updateCampaign() {
    }
}