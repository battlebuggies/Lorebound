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
                "https://imgs.search.brave.com/jI6Ry7SSOrc2o7d8kiuuzQnZTD1aFU02ObMjRrIzrKc/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly9uYXR1/cmJhc2VuaW1nLmJs/b2IuY29yZS53aW5k/b3dzLm5ldC9hcnQt/b2JzLWxnL2FvbGdf/NTU3MGU2NjQtNDY5/ZS00NTQxLTg1ZGYt/OTExZmQ5MGIzZjE5/LmpwZw",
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
                "https://naturporten.dk/media/yootheme/cache/c0/havtaske_2_%C2%A9naturporten-c0e563b3.webp",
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
                "/img/locations/eldoria.jpg",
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
    }

}