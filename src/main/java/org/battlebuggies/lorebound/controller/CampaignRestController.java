package org.battlebuggies.lorebound.controller;

import org.battlebuggies.lorebound.model.Campaign;
import org.battlebuggies.lorebound.service.CampaignService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@CrossOrigin(origins = "*")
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


    @DeleteMapping("/remove/{id}")
    public ResponseEntity<Void> deleteCampaignById(@PathVariable int id) {
        campaignService.deleteCampaignById(id);
        return ResponseEntity.noContent().build();

    }
}
