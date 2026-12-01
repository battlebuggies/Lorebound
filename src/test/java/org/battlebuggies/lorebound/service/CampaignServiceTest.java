package org.battlebuggies.lorebound.service;

import jakarta.persistence.EntityNotFoundException;
import org.battlebuggies.lorebound.dto.CampaignDTO;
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
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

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
    void updateCampaign_ShouldUpdateFieldsAndSave_whenIdExistsAndTitleIsValid() {
        CampaignDTO dto = new CampaignDTO(
                "Dieselpunk empire",
                "New description",
                "https://example.com/banner.png");
        when(campaignRepository.findById(1)).thenReturn(Optional.of(campaign));
        when(campaignRepository.save(any(Campaign.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Campaign result = campaignService.updateCampaign(dto, 1);

        assertEquals("Dieselpunk empire", result.getTitle());
        assertEquals("New description", result.getDescription());
        assertEquals("https://example.com/banner.png", result.getBannerPath());
        verify(campaignRepository).save(campaign);
    }


    @Test
    void updateCampaign_ShouldThrow_whenIdDoesNotExist() {
        CampaignDTO dto = new CampaignDTO("Title", "desc", "https://example.com/banner.png");
        when(campaignRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> campaignService.updateCampaign(dto, 99));

        verify(campaignRepository, never()).save(any());
    }

    @Test
    void updateCampaign_ShouldThrow_whenTitleIsBlank() {
        CampaignDTO dto = new CampaignDTO("", "desc", "https://example.com/banner.png");

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class, () -> campaignService.updateCampaign(dto, 1));

        assertEquals("You need to have a title to update your campaign", exception.getMessage());
        verify(campaignRepository, never()).save(any());
    }
    }