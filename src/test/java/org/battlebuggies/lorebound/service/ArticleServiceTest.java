package org.battlebuggies.lorebound.service;

import org.battlebuggies.lorebound.exceptions.ArticleNotFound;
import org.battlebuggies.lorebound.exceptions.ArticleTypeNotFound;
import org.battlebuggies.lorebound.exceptions.CampaignNotFound;
import org.battlebuggies.lorebound.exceptions.TemplateFieldNotFound;
import org.battlebuggies.lorebound.model.*;
import org.battlebuggies.lorebound.model.dto.ArticleCreate;
import org.battlebuggies.lorebound.model.dto.ArticleEdit;
import org.battlebuggies.lorebound.model.dto.ArticleResponse;
import org.battlebuggies.lorebound.model.dto.FieldValueRequest;
import org.battlebuggies.lorebound.model.dto.TemplateFieldResponse;
import org.battlebuggies.lorebound.repository.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ArticleServiceTest {

    @Mock
    private ArticleRepository articleRepository;

    @Mock
    private CampaignRepository campaignRepository;

    @Mock
    private ArticleTypeRepository articleTypeRepository;

    @Mock
    private TemplateFieldRepository templateFieldRepository;

    @Mock
    private TagService tagService;

    @InjectMocks
    private ArticleService articleService;

    @Test
    void createArticle_shouldSaveArticleSuccessfully() {

        Campaign campaign = new Campaign();
        campaign.setId(1);

        ArticleType articleType =
                new ArticleType(1, "character", null, null);

        TemplateField templateField =
                new TemplateField(10, "Role");

        Set<Tag> tags = Set.of(
                new Tag("Magic"),
                new Tag("Weapon")
        );

        ArticleCreate request = new ArticleCreate(
                "Test Article",
                "https://example.com/image.jpg",
                "character",
                "Article body text",
                "Magic,Weapon",
                1,
                true,
                List.of(
                        new FieldValueRequest(
                                10,
                                "Warrior"
                        )
                )
        );

        when(campaignRepository.findById(1))
                .thenReturn(Optional.of(campaign));

        when(articleTypeRepository.findByTypeIgnoreCase("character"))
                .thenReturn(Optional.of(articleType));

        when(templateFieldRepository.findById(10))
                .thenReturn(Optional.of(templateField));

        when(tagService.getOrCreateTags(any()))
                .thenReturn(tags);

        when(articleRepository.save(any(Article.class)))
                .thenAnswer(invocation -> {
                    Article article = invocation.getArgument(0);
                    article.setId(42);
                    return article;
                });

        int result = articleService.createArticle(request);

        assertEquals(42, result);

        ArgumentCaptor<Article> captor =
                ArgumentCaptor.forClass(Article.class);

        verify(articleRepository).save(captor.capture());

        Article savedArticle = captor.getValue();

        assertEquals("Test Article", savedArticle.getTitle());
        assertEquals(campaign, savedArticle.getCampaign());
        assertEquals(articleType, savedArticle.getArticleType());
        assertEquals(2, savedArticle.getTags().size());
        assertEquals(1, savedArticle.getFields().size());

        FieldValue fieldValue =
                savedArticle.getFields().get(0);

        assertEquals("Warrior", fieldValue.getValue());
        assertEquals(templateField,
                fieldValue.getTemplateField());
    }

    @Test
    void createArticle_shouldThrowCampaignNotFound() {

        ArticleCreate request = new ArticleCreate(
                "Test",
                "img",
                "character",
                "body",
                "Magic",
                99,
                true,
                List.of()
        );

        when(campaignRepository.findById(99))
                .thenReturn(Optional.empty());

        assertThrows(
                CampaignNotFound.class,
                () -> articleService.createArticle(request)
        );

        verify(articleRepository, never())
                .save(any());
    }

    @Test
    void createArticle_shouldThrowArticleTypeNotFound() {

        Campaign campaign = new Campaign();
        campaign.setId(1);

        ArticleCreate request = new ArticleCreate(
                "Test",
                "img",
                "unknown",
                "body",
                "Magic",
                1,
                true,
                List.of()
        );

        when(campaignRepository.findById(1))
                .thenReturn(Optional.of(campaign));

        when(articleTypeRepository
                .findByTypeIgnoreCase("unknown"))
                .thenReturn(Optional.empty());

        assertThrows(
                ArticleTypeNotFound.class,
                () -> articleService.createArticle(request)
        );
    }

    @Test
    void createArticle_shouldThrowTemplateFieldNotFound() {

        Campaign campaign = new Campaign();
        campaign.setId(1);

        ArticleType articleType =
                new ArticleType(1, "character", null, null);

        when(campaignRepository.findById(1))
                .thenReturn(Optional.of(campaign));

        when(articleTypeRepository
                .findByTypeIgnoreCase("character"))
                .thenReturn(Optional.of(articleType));

        when(templateFieldRepository.findById(999))
                .thenReturn(Optional.empty());

        ArticleCreate request = new ArticleCreate(
                "Test",
                "img",
                "character",
                "body",
                "Magic",
                1,
                true,
                List.of(
                        new FieldValueRequest(
                                999,
                                "Warrior"
                        )
                )
        );

        assertThrows(
                TemplateFieldNotFound.class,
                () -> articleService.createArticle(request)
        );
    }

    @Test
    void getArticle_shouldReturnArticleResponse() {

        Campaign campaign = new Campaign();
        campaign.setId(1);

        ArticleType articleType =
                new ArticleType(1, "character", null, null);

        TemplateField templateField =
                new TemplateField(10, "Role");

        FieldValue fieldValue =
                new FieldValue(
                        1,
                        "Warrior",
                        templateField,
                        null
                );

        Tag tag = new Tag("Magic");

        Article article = new Article();

        article.setId(1);
        article.setCampaign(campaign);
        article.setType(articleType);
        article.setTitle("Paladin");
        article.setBody("A holy warrior");
        article.setImgPath("img");
        article.setStatus(true);
        article.setTags(Set.of(tag));
        article.setFields(List.of(fieldValue));

        when(articleRepository.findById(1))
                .thenReturn(Optional.of(article));

        ArticleResponse response =
                articleService.getArticle(1);

        assertEquals(1, response.id());
        assertEquals("Paladin", response.title());
        assertTrue(response.tags().contains("Magic"));
        assertEquals(1, response.fields().size());
    }

    @Test
    void getArticle_shouldThrowArticleNotFound() {

        when(articleRepository.findById(99))
                .thenReturn(Optional.empty());

        assertThrows(
                ArticleNotFound.class,
                () -> articleService.getArticle(99)
        );
    }

    @Test
    void updateArticle_shouldUpdateArticle() {

        TemplateField templateField =
                new TemplateField(10, "Role");

        FieldValue fieldValue =
                new FieldValue(
                        1,
                        "Warrior",
                        templateField,
                        null
                );

        Article article = new Article();

        article.setId(1);
        article.setTitle("Old");
        article.setBody("Old");
        article.setImgPath("old");
        article.setStatus(false);
        article.setFields(
                new ArrayList<>(List.of(fieldValue))
        );

        when(articleRepository.findById(1))
                .thenReturn(Optional.of(article));

        when(tagService.getOrCreateTags(any()))
                .thenReturn(
                        Set.of(new Tag("Magic"))
                );

        ArticleEdit request = new ArticleEdit(
                "New Title",
                "New Body",
                "New Img",
                true,
                Set.of("Magic"),
                List.of(
                        new FieldValueRequest(
                                10,
                                "Arch-Mage"
                        )
                )
        );

        articleService.updateArticle(1, request);

        assertEquals(
                "New Title",
                article.getTitle()
        );

        assertEquals(
                "New Body",
                article.getBody()
        );

        assertEquals(
                "Arch-Mage",
                fieldValue.getValue()
        );

        assertEquals(
                1,
                article.getTags().size()
        );
    }

    @Test
    void updateArticle_shouldThrowArticleNotFound() {

        when(articleRepository.findById(99))
                .thenReturn(Optional.empty());

        ArticleEdit request = new ArticleEdit(
                "Title",
                "Body",
                "img",
                true,
                Set.of(),
                List.of()
        );

        assertThrows(
                ArticleNotFound.class,
                () -> articleService.updateArticle(
                        99,
                        request
                )
        );
    }

    @Test
    void deleteArticle_shouldDeleteArticle() {

        Article article = new Article();
        article.setId(42);

        when(articleRepository.findById(42))
                .thenReturn(Optional.of(article));

        articleService.deleteArticle(42);

        verify(articleRepository).delete(article);
    }

    @Test
    void deleteArticle_shouldThrowArticleNotFound() {

        when(articleRepository.findById(42))
                .thenReturn(Optional.empty());

        assertThrows(
                ArticleNotFound.class,
                () -> articleService.deleteArticle(42)
        );

        verify(articleRepository, never())
                .delete(any());
    }
}