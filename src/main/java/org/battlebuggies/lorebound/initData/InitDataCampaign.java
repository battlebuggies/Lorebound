
package org.battlebuggies.lorebound.initData;

import org.battlebuggies.lorebound.dto.CampaignDTO;
import org.battlebuggies.lorebound.model.Campaign;
import org.battlebuggies.lorebound.repository.CampaignRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class InitDataCampaign implements CommandLineRunner {

    private final CampaignRepository campaignRepository;

    public InitDataCampaign(CampaignRepository campaignRepository) {
        this.campaignRepository = campaignRepository;
    }

    @Override
    public void run(String... args) {

        if (campaignRepository.count() > 0) {
            return;
        }

        campaignRepository.save(new Campaign(
                0,
                "The Shattered Kingdom",
                "An ancient kingdom lies in ruins after a mysterious catastrophe. Explore forgotten cities and uncover its secrets.",
                "/images/campaigns/shattered-kingdom.jpg"
        ));

        campaignRepository.save(new Campaign(
                0,
                "The Dragon Awakening",
                "Dragons, once believed extinct, have begun appearing across the realm. Discover the truth behind their return.",
                "/images/campaigns/dragon-awakening.jpg"
        ));

        campaignRepository.save(new Campaign(
                0,
                "Shadows Over Eldoria",
                "A mysterious darkness spreads across Eldoria. Heroes must discover its source before the kingdom falls.",
                "/images/campaigns/shadows-eldoria.jpg"
        ));

        campaignRepository.save(new Campaign(
                0,
                "The Lost Expedition",
                "An expedition sent to explore the northern wilderness has vanished. Find out what happened to them.",
                "/images/campaigns/lost-expedition.jpg"
        ));

        campaignRepository.save(new Campaign(
                0,
                "Blood of the Ancients",
                "An ancient lineage holds the key to a forgotten civilization and its incredible power.",
                "/images/campaigns/blood-ancients.jpg"
        ));
    }
}
