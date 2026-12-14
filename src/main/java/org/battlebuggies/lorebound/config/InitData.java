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
// ======================================================
// Campaigns
// ======================================================

        Campaign fallenEmpire = campaignRepository.save(
                new Campaign(
                        0,
                        "The Fallen Empire",
                        "A once mighty empire destroyed by arcane war.",
                        "https://cdn.prod.website-files.com/5ef533ae985e4ec69badc014/66dbbdcf2d24625a20237bec_66dbbc5089b1d60204ccee36_GVlvJEzXoAAeH4v.jpeg"
                )
        );

        Campaign runeterra = campaignRepository.save(
                new Campaign(
                        0,
                        "Runeterra Adventures",
                        "Heroes, monsters and ancient relics shape the fate of Runeterra.",
                        "https://cmsassets.rgpub.io/sanity/images/dsfx7636/universe_live/3b37fbd9906411615fcf2e5f00b27bfd372cec12-1598x1080.jpg"
                )
        );

        // ======================================================
// Tags
// ======================================================

        Tag friendly = tagRepository.save(
                new Tag(0, new HashSet<>(), "Friendly")
        );

        Tag hostile = tagRepository.save(
                new Tag(0, new HashSet<>(), "Hostile")
        );

        Tag leader = tagRepository.save(
                new Tag(0, new HashSet<>(), "Leader")
        );

        Tag mage = tagRepository.save(
                new Tag(0, new HashSet<>(), "Mage")
        );

        Tag warrior = tagRepository.save(
                new Tag(0, new HashSet<>(), "Warrior")
        );

        Tag quest = tagRepository.save(
                new Tag(0, new HashSet<>(), "Quest")
        );

        Tag demacia = tagRepository.save(
                new Tag(0, new HashSet<>(), "Demacia")
        );

        Tag noxus = tagRepository.save(
                new Tag(0, new HashSet<>(), "Noxus")
        );

        Tag ionia = tagRepository.save(
                new Tag(0, new HashSet<>(), "Ionia")
        );

        // ======================================================
// TemplateFields
// ======================================================

        TemplateField titleField = templateFieldRepository.save(
                new TemplateField(0, "Title")
        );

        TemplateField regionField = templateFieldRepository.save(
                new TemplateField(0, "Region")
        );

        TemplateField raceField = templateFieldRepository.save(
                new TemplateField(0, "Race")
        );

        TemplateField affiliationField = templateFieldRepository.save(
                new TemplateField(0, "Affiliation")
        );

        TemplateField dangerLevelField = templateFieldRepository.save(
                new TemplateField(0, "Danger Level")
        );

        // ======================================================
// Article Types
// ======================================================

        ArticleType hero = articleTypeRepository.save(
                new ArticleType(
                        0,
                        "Hero",
                        new ArrayList<>(),
                        Set.of(titleField, raceField, regionField)
                )
        );

        ArticleType npc = articleTypeRepository.save(
                new ArticleType(
                        0,
                        "NPC",
                        new ArrayList<>(),
                        Set.of(titleField, affiliationField, regionField)
                )
        );

        ArticleType monster = articleTypeRepository.save(
                new ArticleType(
                        0,
                        "Monster",
                        new ArrayList<>(),
                        Set.of(dangerLevelField, regionField)
                )
        );

        ArticleType item = articleTypeRepository.save(
                new ArticleType(
                        0,
                        "Item",
                        new ArrayList<>(),
                        Set.of(dangerLevelField)
                )
        );

        ArticleType location = articleTypeRepository.save(
                new ArticleType(
                        0,
                        "Location",
                        new ArrayList<>(),
                        Set.of(regionField)
                )
        );

        // ======================================================
// Articles - Fallen Empire
// ======================================================

        Article marcus = articleRepository.save(
                new Article(
                        0,
                        fallenEmpire,
                        "Marcus Ironwood",
                        Set.of(friendly, quest),
                        """
                        Marcus Ironwood is a veteran ranger who has spent most of his life exploring the forgotten lands of the Fallen Empire.
        
                        Few people know the old roads, ruined fortresses, and abandoned watchtowers as well as Marcus. Travelers and adventurers seeking to enter [[Eldoria]] often hire him as a guide, trusting his knowledge of the dangerous wilderness.
        
                        In recent years Marcus has discovered strange signs beneath the ruins. Ancient seals appear broken, crypts have been disturbed, and survivors speak of an undead figure roaming the old battlefields. Marcus fears these events may be connected to the return of the [[Bone Reaper]].
        
                        Though many dismiss these warnings as superstition, Marcus continues his investigations, convinced that something ancient is awakening beneath the heart of the empire.
                        """,
                        "https://dndplaybook.lon1.cdn.digitaloceanspaces.com/production/2916/conversions/01J8PCDJH7QAMDT7ZKMGBH3H43-thumbnail.webp",
                        true,
                        hero,
                        new ArrayList<>()
                )
        );

        Article boneReaper = articleRepository.save(
                new Article(
                        0,
                        fallenEmpire,
                        "Bone Reaper",
                        Set.of(hostile),
                        """
                        The Bone Reaper is one of the most feared legends of the Fallen Empire.
        
                        According to ancient records, the creature was once a respected general who fought during the final years of the Arcane War. When forbidden magical rituals consumed the empire, he was transformed into an undead abomination bound to the ruins he once defended.
        
                        Witnesses describe a towering skeletal warrior clad in corroded armor, carrying a massive blade stained black by centuries of battle. Entire expeditions have disappeared after venturing too close to the outer districts of [[Eldoria]].
        
                        Many scholars believe the Bone Reaper guards secrets buried beneath the city. Others claim the creature is searching for something lost during the empire's collapse. Regardless of its purpose, even experienced adventurers rarely survive an encounter with it.
        
                        The only person known to actively investigate these stories is [[Marcus Ironwood]].
                        """,
                        "https://static.wikia.nocookie.net/blackbandos-homebrew/images/1/14/Path_of_the_reaper_-_Edited.jpg/revision/latest?cb=20171024163115",
                        true,
                        monster,
                        new ArrayList<>()
                )
        );

        Article eldoria = articleRepository.save(
                new Article(
                        0,
                        fallenEmpire,
                        "Eldoria",
                        Set.of(leader),
                        """
                        Eldoria was once the glorious capital of the Fallen Empire and the center of magical learning across the continent.
        
                        At its height, thousands of scholars, nobles, soldiers, and merchants walked its streets. The city's vast libraries contained knowledge gathered from distant lands, while powerful mages conducted experiments that pushed the limits of arcane understanding.
        
                        Everything changed during the Arcane War. A series of magical catastrophes devastated the city and ultimately contributed to the destruction of the empire itself. Entire districts were consumed by magical storms, leaving only shattered walls and abandoned streets behind.
        
                        Today Eldoria stands as a monument to both greatness and arrogance. Treasure hunters regularly travel to the ruins in search of forgotten relics, often guided by [[Marcus Ironwood]]. Many never return.
        
                        Rumors persist that the ancient vaults beneath the city remain intact and that the mysterious [[Bone Reaper]] protects secrets that were never meant to be uncovered.
                        """,
                        "https://images.squarespace-cdn.com/content/v1/63d00bcc43aae3657868830b/1731700630506-TRL58SIJ0YAKLMNY3X4I/Carter+Norman+Phillips.png/",
                        true,
                        location,
                        new ArrayList<>()
                )
        );


// ======================================================
// Articles - Runeterra
// ======================================================

        Article ahri = articleRepository.save(
                new Article(
                        0,
                        runeterra,
                        "Ahri",
                        Set.of(friendly, mage, ionia),
                        """
                        Ahri is a mysterious vastaya who wanders the forests of Ionia searching for forgotten memories and lost fragments of her past.
        
                        Over time she has learned to balance her human emotions with her magical instincts, though her journey remains far from complete. Many stories describe her as both compassionate and dangerous, depending on who is telling them.
        
                        During her travels she frequently crosses paths with [[Yasuo]], whose search for redemption mirrors many of her own struggles.
        
                        Rumours also speak of growing unrest surrounding [[Zed]] and his followers, drawing Ahri into conflicts she would rather avoid.
                        """,
                        "https://ddragon.leagueoflegends.com/cdn/img/champion/splash/Ahri_0.jpg",
                        true,
                        hero,
                        new ArrayList<>()
                )
        );

        Article yasuo = articleRepository.save(
                new Article(
                        0,
                        runeterra,
                        "Yasuo",
                        Set.of(warrior, ionia),
                        """
                        Yasuo is a wandering swordsman who spent years hunted for a crime he did not commit.
        
                        Though his name was eventually cleared, the years of isolation left deep scars. Armed with exceptional skill and guided by the wind itself, Yasuo travels across Runeterra seeking purpose and peace.
        
                        He occasionally works alongside [[Ahri]] and remains watchful of the actions of [[Zed]] and the Order of Shadow.
        
                        Despite his reputation as a lone wanderer, he rarely ignores those in need.
                        """,
                        "https://ddragon.leagueoflegends.com/cdn/img/champion/splash/Yasuo_0.jpg",
                        true,
                        hero,
                        new ArrayList<>()
                )
        );

        Article zed = articleRepository.save(
                new Article(
                        0,
                        runeterra,
                        "Zed",
                        Set.of(hostile, leader, ionia),
                        """
                        Zed leads the Order of Shadow and believes power is necessary to protect Ionia from future invasions.
        
                        Once a student of traditional teachings, he ultimately embraced forbidden shadow magic in pursuit of greater strength.
        
                        To some he is a protector willing to make difficult choices. To others he is a dangerous extremist.
        
                        The return of heroes such as [[Yasuo]] and the growing influence of [[Ahri]] have complicated his plans.
                        """,
                        "https://ddragon.leagueoflegends.com/cdn/img/champion/splash/Zed_0.jpg",
                        true,
                        npc,
                        new ArrayList<>()
                )
        );

        Article garen = articleRepository.save(
                new Article(
                        0,
                        runeterra,
                        "Garen",
                        Set.of(friendly, warrior, demacia),
                        """
                        Garen Crownguard serves as one of Demacia's greatest champions and military commanders.
        
                        Known for his courage and unwavering loyalty, he has spent years defending his homeland against threats both foreign and domestic.
        
                        Much of his career has been shaped by ongoing tensions with [[Noxus Prime]], whose armies constantly pressure Demacia's borders.
        
                        His relationship with [[Lux]] often forces him to question long-held beliefs about magic and duty.
                        """,
                        "https://ddragon.leagueoflegends.com/cdn/img/champion/splash/Garen_0.jpg",
                        false,
                        hero,
                        new ArrayList<>()
                )
        );

        Article lux = articleRepository.save(
                new Article(
                        0,
                        runeterra,
                        "Lux",
                        Set.of(friendly, mage, demacia),
                        """
                        Luxanna Crownguard possesses powerful light magic in a kingdom that openly distrusts sorcery.
        
                        Forced to hide her abilities for much of her life, Lux dreams of creating a future where magic is no longer feared.
        
                        While she remains devoted to Demacia, she often challenges the traditions that shape its society.
        
                        Her brother [[Garen]] remains her closest ally despite their differing views.
                        """,
                        "https://ddragon.leagueoflegends.com/cdn/img/champion/splash/Lux_0.jpg",
                        true,
                        hero,
                        new ArrayList<>()
                )
        );

        Article noxusPrime = articleRepository.save(
                new Article(
                        0,
                        runeterra,
                        "Noxus Prime",
                        Set.of(leader, noxus),
                        """
                        Noxus Prime stands as the capital of the Noxian Empire and one of the largest cities in Runeterra.
        
                        Generals, politicians and warlords compete for influence within its massive walls, shaping the future of the empire through strategy, diplomacy and conquest.
        
                        Decisions made in Noxus Prime often affect distant nations, including Demacia and Ionia.
        
                        Many of the conflicts involving [[Garen]] can ultimately be traced back to this city.
                        """,
                        "https://wiki.leagueoflegends.com/en-us/images/thumb/Arena_Noxus_background.png/640px-Arena_Noxus_background.png?c9948",
                        true,
                        location,
                        new ArrayList<>()
                )
        );

        Article soulrender = articleRepository.save(
                new Article(
                        0,
                        runeterra,
                        "Soulrender",
                        Set.of(hostile, quest),
                        """
                        Soulrender is a legendary weapon forged through forbidden magic long forgotten by the modern world.
        
                        Ancient stories claim the blade can bind fragments of a victim's spirit, granting terrible power to its wielder.
        
                        Because of these legends, treasure hunters and scholars have searched for centuries to uncover its resting place.
        
                        Both [[Zed]] and [[Elder Mage Talan]] have shown interest in the artifact.
                        """,
                        "https://cdna.artstation.com/p/assets/images/images/098/701/912/large/anhduc-hoang-sword1.webp?1777830434",
                        true,
                        item,
                        new ArrayList<>()
                )
        );

        Article shadowDrake = articleRepository.save(
                new Article(
                        0,
                        runeterra,
                        "Shadow Drake",
                        Set.of(hostile, quest),
                        """
                        The Shadow Drake is a rare and terrifying creature said to dwell in remote mountain ranges.
        
                        Its scales absorb light and its presence leaves entire valleys shrouded in unnatural darkness.
        
                        According to local legends, the beast guards clues leading to the location of [[Soulrender]].
        
                        Numerous adventurers have attempted the journey, though few have returned.
                        """,
                        "https://th.bing.com/th/id/OIP.UtP9PZmzNYeVW7EMNHoaiQHaE8?w=266&h=180&c=7&r=0&o=7&dpr=1.5&pid=1.7&rm=3",
                        true,
                        monster,
                        new ArrayList<>()
                )
        );

        Article talan = articleRepository.save(
                new Article(
                        0,
                        runeterra,
                        "Elder Mage Talan",
                        Set.of(friendly, mage, quest),
                        """
                        Elder Mage Talan is a respected scholar who has dedicated his life to studying magical artifacts and forgotten histories.
        
                        His extensive research has uncovered references to relics believed lost for centuries, including the infamous [[Soulrender]].
        
                        Talan fears the consequences should the artifact fall into the wrong hands and has spent years gathering information about its location.
        
                        His investigations have attracted the attention of both [[Ahri]] and [[Zed]].
                        """,
                        "https://i.pinimg.com/originals/9c/33/2d/9c332dd16e7bc07f0f13a78887b6877a.jpg",
                        true,
                        npc,
                        new ArrayList<>()
                )
        );

        // ======================================================
// Field Values - Fallen Empire
// ======================================================

        fieldValueRepository.save(
                new FieldValue(
                        0,
                        "Guide of the Ruins",
                        titleField,
                        marcus
                )
        );

        fieldValueRepository.save(
                new FieldValue(
                        0,
                        "Human",
                        raceField,
                        marcus
                )
        );

        fieldValueRepository.save(
                new FieldValue(
                        0,
                        "Fallen Empire",
                        regionField,
                        marcus
                )
        );

        fieldValueRepository.save(
                new FieldValue(
                        0,
                        "Very High",
                        dangerLevelField,
                        boneReaper
                )
        );

        fieldValueRepository.save(
                new FieldValue(
                        0,
                        "Eldorian Battlefields",
                        regionField,
                        boneReaper
                )
        );

        fieldValueRepository.save(
                new FieldValue(
                        0,
                        "Fallen Empire",
                        regionField,
                        eldoria
                )
        );


// ======================================================
// Field Values - Runeterra
// ======================================================

        fieldValueRepository.save(
                new FieldValue(
                        0,
                        "The Nine-Tailed Fox",
                        titleField,
                        ahri
                )
        );

        fieldValueRepository.save(
                new FieldValue(
                        0,
                        "Vastaya",
                        raceField,
                        ahri
                )
        );

        fieldValueRepository.save(
                new FieldValue(
                        0,
                        "Ionia",
                        regionField,
                        ahri
                )
        );

        fieldValueRepository.save(
                new FieldValue(
                        0,
                        "The Unforgiven",
                        titleField,
                        yasuo
                )
        );

        fieldValueRepository.save(
                new FieldValue(
                        0,
                        "Human",
                        raceField,
                        yasuo
                )
        );

        fieldValueRepository.save(
                new FieldValue(
                        0,
                        "Ionia",
                        regionField,
                        yasuo
                )
        );

        fieldValueRepository.save(
                new FieldValue(
                        0,
                        "Master of Shadows",
                        titleField,
                        zed
                )
        );

        fieldValueRepository.save(
                new FieldValue(
                        0,
                        "Order of Shadow",
                        affiliationField,
                        zed
                )
        );

        fieldValueRepository.save(
                new FieldValue(
                        0,
                        "Ionia",
                        regionField,
                        zed
                )
        );

        fieldValueRepository.save(
                new FieldValue(
                        0,
                        "The Might of Demacia",
                        titleField,
                        garen
                )
        );

        fieldValueRepository.save(
                new FieldValue(
                        0,
                        "Human",
                        raceField,
                        garen
                )
        );

        fieldValueRepository.save(
                new FieldValue(
                        0,
                        "Demacia",
                        regionField,
                        garen
                )
        );

        fieldValueRepository.save(
                new FieldValue(
                        0,
                        "Lady of Luminosity",
                        titleField,
                        lux
                )
        );

        fieldValueRepository.save(
                new FieldValue(
                        0,
                        "Human",
                        raceField,
                        lux
                )
        );

        fieldValueRepository.save(
                new FieldValue(
                        0,
                        "Demacia",
                        regionField,
                        lux
                )
        );

        fieldValueRepository.save(
                new FieldValue(
                        0,
                        "Noxus",
                        regionField,
                        noxusPrime
                )
        );

        fieldValueRepository.save(
                new FieldValue(
                        0,
                        "Extreme",
                        dangerLevelField,
                        soulrender
                )
        );

        fieldValueRepository.save(
                new FieldValue(
                        0,
                        "Very High",
                        dangerLevelField,
                        shadowDrake
                )
        );

        fieldValueRepository.save(
                new FieldValue(
                        0,
                        "Northern Mountains",
                        regionField,
                        shadowDrake
                )
        );

        fieldValueRepository.save(
                new FieldValue(
                        0,
                        "Archmage",
                        titleField,
                        talan
                )
        );

        fieldValueRepository.save(
                new FieldValue(
                        0,
                        "Independent Scholar",
                        affiliationField,
                        talan
                )
        );

        fieldValueRepository.save(
                new FieldValue(
                        0,
                        "Ionia",
                        regionField,
                        talan
                )
        );
    }

}