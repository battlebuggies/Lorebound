package org.battlebuggies.lorebound.controller;

import org.battlebuggies.lorebound.dto.CampaignDTO;
import org.battlebuggies.lorebound.model.Campaign;
import org.battlebuggies.lorebound.service.CampaignService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/campaign")
public class CampaignRestController {
    private final CampaignService campaignService;

    public CampaignRestController(CampaignService campaignService) {
        this.campaignService = campaignService;
    }

    @GetMapping()
    public List<Campaign> getAllCampaigns() {
        return campaignService.getAllCampaigns();
    }

    @GetMapping("/{id}")
    public Optional<Campaign> getCampaignById(@PathVariable int id) {
        return campaignService.getCampaignById(id);
    }

    /**
     * In case we need a function for searching for a campaign
     */
    @GetMapping("title/{title}")
    public Optional<Campaign> getCampaignByTitle(@PathVariable String title) {
        return campaignService.getCampaignByTitle(title);
    }

    @PostMapping
    public ResponseEntity<Campaign> postCampaign(@RequestBody CampaignDTO campaign) {
        Campaign saveCampaign = campaignService.createCampaign(campaign);

        return new ResponseEntity<>(saveCampaign, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Campaign> putCampaign(@PathVariable int id, @RequestBody CampaignDTO campaignDTO) {
        Campaign updateCampaign = campaignService.updateCampaign(campaignDTO, id);
        return new ResponseEntity<>(updateCampaign, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteCampaign(@PathVariable int id) {
        campaignService.deleteCampaignById(id);
        return ResponseEntity.noContent().build();

    }
}