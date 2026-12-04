
package org.battlebuggies.lorebound.initData;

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
                "https://p325k7wa.twic.pics/high/elden-ring/elden-ring/08-shadow-of-the-erdtree/elden-ring-expansion-SOTE/00-page-content/ERSOTE-header-mobile.jpg?twic=v1/resize=760/step=10/quality=80"
        ));

        campaignRepository.save(new Campaign(
                0,
                "The Dragon Awakening",
                "Dragons, once believed extinct, have begun appearing across the realm. Discover the truth behind their return.",
                "https://encrypted-tbn3.gstatic.com/images?q=tbn:ANd9GcRXTwjskVZOmNaFXPvTwNn6CO-ALo-FptK8Lis7R1B8y1qY903T"
        ));

        campaignRepository.save(new Campaign(
                0,
                "Shadows Over Eldoria",
                "A mysterious darkness spreads across Eldoria. Heroes must discover its source before the kingdom falls.",
                "https://static.bandainamcoent.eu/high/elden-ring/elden-ring/00-page-setup/elden-ring-new-header-mobile.jpg"
        ));

        campaignRepository.save(new Campaign(
                0,
                "The Lost Expedition",
                "An expedition sent to explore the northern wilderness has vanished. Find out what happened to them.",
                "https://platform.vox.com/wp-content/uploads/sites/2/chorus/uploads/chorus_asset/file/23324816/elden_1.png?quality=90&strip=all&crop=7.8125,0,84.375,100"
        ));

        campaignRepository.save(new Campaign(
                0,
                "Blood of the Ancients",
                "An ancient lineage holds the key to a forgotten civilization and its incredible power.",
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTgoYpPw9ODPTsnZ0srNsgrBiq9f7vbxhgZwbTeVoEqUw&s=10"
        ));
    }
}
