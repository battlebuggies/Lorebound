package org.battlebuggies.lorebound.config;

import org.battlebuggies.lorebound.model.*;
import org.battlebuggies.lorebound.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

@Profile("dev")
@Component
public class InitData implements CommandLineRunner {

    private final CampaignRepository campaignRepository;
    private final TagRepository tagRepository;
    private final TemplateFieldRepository templateFieldRepository;
    private final ArticleTypeRepository articleTypeRepository;
    private final ArticleRepository articleRepository;
    private final FieldValueRepository fieldValueRepository;

    public InitData(
            CampaignRepository campaignRepository,
            TagRepository tagRepository,
            TemplateFieldRepository templateFieldRepository,
            ArticleTypeRepository articleTypeRepository,
            ArticleRepository articleRepository,
            FieldValueRepository fieldValueRepository) {

        this.campaignRepository = campaignRepository;
        this.tagRepository = tagRepository;
        this.templateFieldRepository = templateFieldRepository;
        this.articleTypeRepository = articleTypeRepository;
        this.articleRepository = articleRepository;
        this.fieldValueRepository = fieldValueRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        // Campaigns
        Campaign fallenEmpire = campaignRepository.save(
                new Campaign(
                        0,
                        "The Fallen Empire",
                        "A once mighty empire destroyed by arcane war.",
                        "https://cdn.prod.website-files.com/5ef533ae985e4ec69badc014/66dbbdcf2d24625a20237bec_66dbbc5089b1d60204ccee36_GVlvJEzXoAAeH4v.jpeg"
                )
        );

        Campaign whispersNorth = campaignRepository.save(
                new Campaign(
                        0,
                        "Whispers of the North",
                        "Ancient horrors awaken beneath the ice.",
                        "/images/whispers-north.jpg"
                )
        );


        // Tags
        Tag friendly = tagRepository.save(new Tag(0, new HashSet<>(),"Friendly"));
        Tag hostile = tagRepository.save(new Tag(0, new HashSet<>(),"Hostile"));
        Tag quest = tagRepository.save(new Tag(0, new HashSet<>(),"Quest"));
        Tag city = tagRepository.save(new Tag(0, new HashSet<>(),"City"));
        Tag undead = tagRepository.save(new Tag(0, new HashSet<>(),"Undead"));


        // TemplateFields
        TemplateField race = templateFieldRepository.save(
                new TemplateField(0, "Race")
        );

        TemplateField occupation = templateFieldRepository.save(
                new TemplateField(0, "Occupation")
        );

        TemplateField challengeRating = templateFieldRepository.save(
                new TemplateField(0, "CR")
        );

        TemplateField habitat = templateFieldRepository.save(
                new TemplateField(0, "Habitat")
        );

        TemplateField population = templateFieldRepository.save(
                new TemplateField(0, "Population")
        );

        TemplateField region = templateFieldRepository.save(
                new TemplateField(0, "Region")
        );

        // ArticleTypes
        ArticleType item = articleTypeRepository.save(new ArticleType(
                0,
                "Item",
                new ArrayList<>(),
                Set.of(race, occupation)
        ));

        ArticleType monster = articleTypeRepository.save(new ArticleType(
                0,
                "Monster",
                new ArrayList<>(),
                Set.of(challengeRating, habitat)
        ));

        ArticleType religion = articleTypeRepository.save(new ArticleType(
                0,
                "Religion",
                new ArrayList<>(),
                Set.of(population, region)
        ));

        ArticleType organization = articleTypeRepository.save(new ArticleType(
                0,
                "Organization",
                new ArrayList<>(),
                Set.of(population, region)
        ));


        // Articles
        Article marcus = articleRepository.save(new Article(
                0,
                fallenEmpire,
                "Marcus Ironwood",
                Set.of(friendly, quest),
                "A veteran ranger who guides travelers through the ruins of the old empire.",
                "https://dndplaybook.lon1.cdn.digitaloceanspaces.com/production/2916/conversions/01J8PCDJH7QAMDT7ZKMGBH3H43-thumbnail.webp",
                true,
                item,
                new ArrayList<>()
        ));

        Article boneReaper = articleRepository.save(new Article(
                0,
                fallenEmpire,
                "Bone Reaper",
                Set.of(hostile, undead),
                "An undead horror haunting ancient battlefields.",
                "https://static.wikia.nocookie.net/blackbandos-homebrew/images/1/14/Path_of_the_reaper_-_Edited.jpg/revision/latest?cb=20171024163115",
                true,
                monster,
                new ArrayList<>()
        ));

        Article eldoria = articleRepository.save(new Article(
                0,
                fallenEmpire,
                "Eldoria",
                Set.of(city),
                "The former capital of the empire.",
                "https://images.squarespace-cdn.com/content/v1/63d00bcc43aae3657868830b/1731700630506-TRL58SIJ0YAKLMNY3X4I/Carter+Norman+Phillips.png/",
                true,
                organization,
                new ArrayList<>()
        ));


        // FieldValues
        FieldValue raceValue = fieldValueRepository.save(new FieldValue(
                0,
                "Human",
                race,
                marcus
        ));

        FieldValue occupationValue = fieldValueRepository.save(new FieldValue(
                0,
                "Ranger",
                occupation,
                marcus
        ));

        FieldValue crValue = fieldValueRepository.save(new FieldValue(
                0,
                "8",
                challengeRating,
                boneReaper
        ));

        FieldValue habitatValue = fieldValueRepository.save(new FieldValue(
                0,
                "Battlefield",
                habitat,
                boneReaper
        ));

        FieldValue populationValue = fieldValueRepository.save(new FieldValue(
                0,
                "12000",
                population,
                eldoria
        ));

        FieldValue regionValue = fieldValueRepository.save(new FieldValue(
                0,
                "Central Empire",
                region,
                eldoria
        ));


        // ===== League of Legends campaign =====
        // Tags are the champion roles from Riot's champion data - check them against the current patch.


        Campaign leagueOfLegends = campaignRepository.save(
                new Campaign(
                        0,
                        "League of Legends: Runeterra",
                        "Champions from across Runeterra and the conflicts that shape the world.",
                        "https://cmsassets.rgpub.io/sanity/images/dsfx7636/universe_live/3b37fbd9906411615fcf2e5f00b27bfd372cec12-1598x1080.jpg?accountingTag=LoL"
        ));

        // Tags
        Tag mage = tagRepository.save(new Tag(0, new HashSet<>(), "Mage"));
        Tag assassin = tagRepository.save(new Tag(0, new HashSet<>(), "Assassin"));
        Tag fighter = tagRepository.save(new Tag(0, new HashSet<>(), "Fighter"));
        Tag marksman = tagRepository.save(new Tag(0, new HashSet<>(), "Marksman"));
        Tag support = tagRepository.save(new Tag(0, new HashSet<>(), "Support"));
        Tag tank = tagRepository.save(new Tag(0, new HashSet<>(), "Tank"));

        // TemplateField (Region is reused from above)
        TemplateField championTitle = templateFieldRepository.save(
                new TemplateField(0, "Title")
        );

        // ArticleType
        ArticleType champion = articleTypeRepository.save(new ArticleType(
                0,
                "Champion",
                new ArrayList<>(),
                Set.of(championTitle, region)
        ));

        // Articles
        Article ahri = articleRepository.save(new Article(
                0,
                leagueOfLegends,
                "Ahri",
                Set.of(mage, assassin),
                "A fox-like vastaya from Ionia who charms her prey before drawing out their life essence.",
                "https://ddragon.leagueoflegends.com/cdn/img/champion/splash/Ahri_0.jpg",
                true,
                champion,
                new ArrayList<>()
        ));

        Article garen = articleRepository.save(new Article(
                0,
                leagueOfLegends,
                "Garen",
                Set.of(fighter, tank),
                "Demacia's disciplined vanguard, a stalwart soldier who fights in service of his kingdom.",
                "https://ddragon.leagueoflegends.com/cdn/img/champion/splash/Garen_0.jpg",
                true,
                champion,
                new ArrayList<>()
        ));

        Article jinx = articleRepository.save(new Article(
                0,
                leagueOfLegends,
                "Jinx",
                Set.of(marksman),
                "A chaotic, rocket-happy criminal from Zaun who leaves destruction wherever she goes.",
                "https://ddragon.leagueoflegends.com/cdn/img/champion/splash/Jinx_0.jpg",
                true,
                champion,
                new ArrayList<>()
        ));

        Article lux = articleRepository.save(new Article(
                0,
                leagueOfLegends,
                "Lux",
                Set.of(mage, support),
                "A Demacian mage who hides her talent for light magic from a kingdom that fears magic.",
                "https://ddragon.leagueoflegends.com/cdn/img/champion/splash/Lux_0.jpg",
                true,
                champion,
                new ArrayList<>()
        ));

        Article yasuo = articleRepository.save(new Article(
                0,
                leagueOfLegends,
                "Yasuo",
                Set.of(fighter, assassin),
                "An Ionian swordsman, hunted for a crime he did not commit, who wanders with his wind-bound blade.",
                "https://ddragon.leagueoflegends.com/cdn/img/champion/splash/Yasuo_0.jpg",
                true,
                champion,
                new ArrayList<>()
        ));

        Article thresh = articleRepository.save(new Article(
                0,
                leagueOfLegends,
                "Thresh",
                Set.of(support, fighter),
                "A sadistic spirit from the Shadow Isles who collects souls and torments them in his lantern.",
                "https://ddragon.leagueoflegends.com/cdn/img/champion/splash/Thresh_0.jpg",
                true,
                champion,
                new ArrayList<>()
        ));

        Article leona = articleRepository.save(new Article(
                0,
                leagueOfLegends,
                "Leona",
                Set.of(tank, support),
                "A devoted warrior of the Solari who wields the power of the sun on Mount Targon.",
                "https://ddragon.leagueoflegends.com/cdn/img/champion/splash/Leona_0.jpg",
                true,
                champion,
                new ArrayList<>()
        ));

        Article ashe = articleRepository.save(new Article(
                0,
                leagueOfLegends,
                "Ashe",
                Set.of(marksman, support),
                "Frost archer and leader of the Avarosan tribe, who hopes to unite the Freljord.",
                "https://ddragon.leagueoflegends.com/cdn/img/champion/splash/Ashe_0.jpg",
                true,
                champion,
                new ArrayList<>()
        ));

        Article darius = articleRepository.save(new Article(
                0,
                leagueOfLegends,
                "Darius",
                Set.of(fighter, tank),
                "A Noxian general who believes strength is the only law, and the iron fist of the empire.",
                "https://ddragon.leagueoflegends.com/cdn/img/champion/splash/Darius_0.jpg",
                true,
                champion,
                new ArrayList<>()
        ));

        Article zed = articleRepository.save(new Article(
                0,
                leagueOfLegends,
                "Zed",
                Set.of(assassin),
                "Leader of the Order of Shadow, who turned to forbidden shadow magic in pursuit of power.",
                "https://ddragon.leagueoflegends.com/cdn/img/champion/splash/Zed_0.jpg",                true,
                champion,
                new ArrayList<>()
        ));

        Article leeSin = articleRepository.save(new Article(
                0,
                leagueOfLegends,
                "Lee Sin",
                Set.of(fighter, assassin),
                "A blind monk of Ionia who fights with the discipline of the dragon spirit.",
                "https://ddragon.leagueoflegends.com/cdn/img/champion/splash/LeeSin_0.jpg",
                true,
                champion,
                new ArrayList<>()
        ));

        Article teemo = articleRepository.save(new Article(
                0,
                leagueOfLegends,
                "Teemo",
                Set.of(marksman, assassin),
                "A cheerful yordle scout from Bandle City who sets mushroom traps with ruthless enthusiasm.",
                "https://ddragon.leagueoflegends.com/cdn/img/champion/splash/Teemo_0.jpg",
                true,
                champion,
                new ArrayList<>()
        ));

        // FieldValues
        FieldValue ahriTitle = fieldValueRepository.save(new FieldValue(
                0,
                "the Nine-Tailed Fox",
                championTitle,
                ahri
        ));

        FieldValue ahriRegion = fieldValueRepository.save(new FieldValue(
                0,
                "Ionia",
                region,
                ahri
        ));

        FieldValue garenTitle = fieldValueRepository.save(new FieldValue(
                0,
                "The Might of Demacia",
                championTitle,
                garen
        ));

        FieldValue garenRegion = fieldValueRepository.save(new FieldValue(
                0,
                "Demacia",
                region,
                garen
        ));

        FieldValue jinxTitle = fieldValueRepository.save(new FieldValue(
                0,
                "the Loose Cannon",
                championTitle,
                jinx
        ));

        FieldValue jinxRegion = fieldValueRepository.save(new FieldValue(
                0,
                "Zaun",
                region,
                jinx
        ));

        FieldValue luxTitle = fieldValueRepository.save(new FieldValue(
                0,
                "the Lady of Luminosity",
                championTitle,
                lux
        ));

        FieldValue luxRegion = fieldValueRepository.save(new FieldValue(
                0,
                "Demacia",
                region,
                lux
        ));

        FieldValue yasuoTitle = fieldValueRepository.save(new FieldValue(
                0,
                "the Unforgiven",
                championTitle,
                yasuo
        ));

        FieldValue yasuoRegion = fieldValueRepository.save(new FieldValue(
                0,
                "Ionia",
                region,
                yasuo
        ));

        FieldValue threshTitle = fieldValueRepository.save(new FieldValue(
                0,
                "the Chain Warden",
                championTitle,
                thresh
        ));

        FieldValue threshRegion = fieldValueRepository.save(new FieldValue(
                0,
                "Shadow Isles",
                region,
                thresh
        ));

        FieldValue leonaTitle = fieldValueRepository.save(new FieldValue(
                0,
                "the Radiant Dawn",
                championTitle,
                leona
        ));

        FieldValue leonaRegion = fieldValueRepository.save(new FieldValue(
                0,
                "Targon",
                region,
                leona
        ));

        FieldValue asheTitle = fieldValueRepository.save(new FieldValue(
                0,
                "the Frost Archer",
                championTitle,
                ashe
        ));

        FieldValue asheRegion = fieldValueRepository.save(new FieldValue(
                0,
                "Freljord",
                region,
                ashe
        ));

        FieldValue dariusTitle = fieldValueRepository.save(new FieldValue(
                0,
                "the Hand of Noxus",
                championTitle,
                darius
        ));

        FieldValue dariusRegion = fieldValueRepository.save(new FieldValue(
                0,
                "Noxus",
                region,
                darius
        ));

        FieldValue zedTitle = fieldValueRepository.save(new FieldValue(
                0,
                "the Master of Shadows",
                championTitle,
                zed
        ));

        FieldValue zedRegion = fieldValueRepository.save(new FieldValue(
                0,
                "Ionia",
                region,
                zed
        ));

        FieldValue leeSinTitle = fieldValueRepository.save(new FieldValue(
                0,
                "the Blind Monk",
                championTitle,
                leeSin
        ));

        FieldValue leeSinRegion = fieldValueRepository.save(new FieldValue(
                0,
                "Ionia",
                region,
                leeSin
        ));

        FieldValue teemoTitle = fieldValueRepository.save(new FieldValue(
                0,
                "the Swift Scout",
                championTitle,
                teemo
        ));

        FieldValue teemoRegion = fieldValueRepository.save(new FieldValue(
                0,
                "Bandle City",
                region,
                teemo
        ));
    }

}