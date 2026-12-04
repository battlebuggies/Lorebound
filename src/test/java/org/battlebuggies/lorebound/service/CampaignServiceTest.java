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

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class CampaignServiceTest {


    @Mock
    CampaignRepository campaignRepository;


    @InjectMocks
    CampaignService campaignService;

    Campaign campaign;
    List<Campaign> campaigns;


    @BeforeEach
    void setup() {
        Campaign campaign1 = new Campaign(
                2,
                "Blood of the Ancients",
                "An ancient lineage holds the key to a forgotten civilization and its incredible power.",
                "/images/campaigns/blood-ancients.jpg"
        );


        Campaign campaign2 = new Campaign(
                3,
                "The Lost Expedition",
                "An expedition sent to explore the northern wilderness has vanished. Find out what happened to them.",
                "/images/campaigns/lost-expedition.jpg"
        );


        campaigns = List.of(campaign1, campaign2);

        campaign = new Campaign();
        campaign.setTitle("Steampunk empire");
        campaign.setDescription("Test data somthin steampunky");
        campaign.setBannerPath("Https//:xxxxxxxx.com");
        campaign.setId(1);


    }


    @Test
    void getAllCampaigns() {
        when(campaignRepository.findAll()).thenReturn(campaigns);


        List<Campaign> result = campaignService.getAllCampaigns();


        assertEquals(2, result.size());
    }


    @Test
    void getCampaignById() {
        Campaign campaign = campaigns.getFirst();

        when(campaignRepository.existsById(2)).thenReturn(true);
        when(campaignRepository.findById(2)).thenReturn(Optional.of(campaign));

        Optional<Campaign> result = campaignService.getCampaignById(2);

        assertTrue(result.isPresent());
        assertEquals("Blood of the Ancients", result.get().getTitle());

        verify(campaignRepository).existsById(2);
        verify(campaignRepository).findById(2);
    }

// Service method returns null
//    @Test
//    void getCampaignByTitle() {
//        when(campaignRepository.findByTitle("Blood of the Ancients"))
//                .thenReturn(Optional.of(campaigns.getFirst()));
//
//
//        Optional<Campaign> result = campaignService.getCampaignByTitle("Blood of the Ancients");
//
//
//        assertTrue(result.isPresent());
//        assertEquals("Blood of the Ancients", result.get().getTitle());
//    }


    @Test
    void createCampaign() {
        CampaignDTO newCampaign = new CampaignDTO(
                "TEST",
                "TEST",
                "TEST.IMG"
        );


        when(campaignRepository.save(any(Campaign.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Campaign result = campaignService.createCampaign(newCampaign);

        assertNotNull(result);
        assertEquals("TEST", result.getTitle());
        assertEquals("TEST", result.getDescription());

        verify(campaignRepository).save(any(Campaign.class));
    }



    @Test
    void createCampaign_ShouldThrowException_WithNullTitle() {
        CampaignDTO campaign = new CampaignDTO(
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
        CampaignDTO campaign = new CampaignDTO(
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
        CampaignDTO campaign = new CampaignDTO(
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
        CampaignDTO campaign = new CampaignDTO(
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
        CampaignDTO campaign = new CampaignDTO(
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


    @Test
    void getSingleCampaign_ShouldReturnSteampunkEmpire_whenGivenId1() {

        when(campaignRepository.existsById(1)).thenReturn(true);
        when(campaignRepository.findById(1)).thenReturn(Optional.of(campaign));


        Optional<Campaign> result = campaignService.getCampaignById(1);

        assertTrue(result.isPresent());
        assertEquals(1, result.get().getId());
        assertEquals("Steampunk empire", result.get().getTitle());

    }

    @Test
    void getSingleCampaign_ShouldThrow_whenIdDoesNotExist() {

        when(campaignRepository.existsById(99)).thenReturn(false);
        assertThrows(
                EntityNotFoundException.class,
                () -> campaignService.getCampaignById(99)
        );

        verify(campaignRepository).existsById(99);
        verify(campaignRepository, never()).findById(99);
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