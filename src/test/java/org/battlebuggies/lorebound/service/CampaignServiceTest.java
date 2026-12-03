package org.battlebuggies.lorebound.service;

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

import static org.junit.jupiter.api.Assertions.*;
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

        campaigns = List.of(campaign1, campaign2);

    }

    @Test
    void getAllCampaigns() {
        when(campaignRepository.findAll()).thenReturn(campaigns);

        List<Campaign> result = campaignService.getAllCampaigns();

        assertEquals(2, result.size());
    }

    @Test
    void getCampaignById() {
        when(campaignRepository.findById(0)).thenReturn(Optional.of(campaigns.getFirst()));

        Optional<Campaign> result = campaignService.getCampaignById(0);

        assertTrue(result.isPresent());
        assertEquals("Blood of the Ancients", result.get().getTitle());


    }

    @Test
    void getCampaignByTitle() {
        when(campaignRepository.findByTitle("Blood of the Ancients"))
                .thenReturn(Optional.of(campaigns.getFirst()));

        Optional<Campaign> result = campaignService.getCampaignByTitle("Blood of the Ancients");

        assertTrue(result.isPresent());
        assertEquals("Blood of the Ancients", result.get().getTitle());
    }

    @Test
    void createCampaign() {
        Campaign newCampaign = new Campaign(
                2,
                "TEST",
                "TEST",
                "TEST.IMG"
        );

        when(campaignRepository.findByTitle("TEST"))
                .thenReturn(Optional.empty());

        when(campaignRepository.save(newCampaign)).thenReturn(newCampaign);

        Campaign result = campaignService.createCampaign(newCampaign);

        assertNotNull(result);
        assertEquals("TEST", result.getTitle());
        verify(campaignRepository).save(newCampaign);
    }

    /*
        __________________________________________________________________
        Test For various validations for creating campaigns
    */

    @Test
    void createCampaign_ShouldThrowException_WithNullTitle() {
        Campaign campaign = new Campaign(
                2,
                null,
                "A valid description",
                "/images/test.jpg"
        );

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> campaignService.createCampaign(campaign));


        assertEquals("Campaign must have a name", exception.getMessage());
        verify(campaignRepository, never()).save(any());
    }

    @Test
    void createCampaign_ShouldThrowException_WithBlankTitle() {
        Campaign campaign = new Campaign(
                2,
                " ",
                "A valid description",
                "/images/test.jpg"
        );

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> campaignService.createCampaign(campaign));


        assertEquals("Campaign must have a name", exception.getMessage());
        verify(campaignRepository, never()).save(any());
    }
    @Test
    void createCampaign_ShouldThrowException_WithNullDescription() {
        Campaign campaign = new Campaign(
                2,
                "Valid title",
                null,
                "/images/test.jpg"
        );

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> campaignService.createCampaign(campaign));


        assertEquals("Campaign must have a description", exception.getMessage());
        verify(campaignRepository, never()).save(any());
    }

    @Test
    void createCampaign_ShouldThrowException_WithBlankDescription() {
        Campaign campaign = new Campaign(
                2,
                "title",
                " ",
                "/images/test.jpg"
        );

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> campaignService.createCampaign(campaign)
        );

        assertEquals("Campaign must have a description",
                exception.getMessage());

        verify(campaignRepository, never()).save(any());
    }

    @Test
    void createCampaign_ShouldThrowException_WithDuplicateTitle() {
        Campaign campaign = new Campaign(
                0,
                "TEST",
                "TEST",
                "TEST.IMG"
        );

        when(campaignRepository.findByTitle("TEST"))
                .thenReturn(Optional.of(campaigns.getFirst()));

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> campaignService.createCampaign(campaign)
        );

        assertEquals("Campaign title already taken! Try another one",
                exception.getMessage());

        verify(campaignRepository, never()).save(any());
    }
}
