package org.battlebuggies.lorebound.controller;

import jdk.jshell.Snippet;
import org.battlebuggies.lorebound.dto.CampaignDTO;
import org.battlebuggies.lorebound.model.Campaign;
import org.battlebuggies.lorebound.service.CampaignService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/campaign")
@CrossOrigin(origins = "*")

public class CampaignController {

    private final CampaignService campaignService;

    public CampaignController(CampaignService campaignService) {
        this.campaignService = campaignService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Campaign> getSingleCampaign(@PathVariable int id){
        Campaign campaign = campaignService.getSingleCampaign(id);
        return new ResponseEntity<>(campaign, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Campaign> putCampaign(@PathVariable int id, @RequestBody CampaignDTO campaignDTO) {
    Campaign updateCampaign = campaignService.updateCampaign(campaignDTO, id);
    return new ResponseEntity<>(updateCampaign, HttpStatus.OK);
    }
}
