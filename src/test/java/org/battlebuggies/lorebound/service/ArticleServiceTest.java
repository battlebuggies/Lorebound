package org.battlebuggies.lorebound.service;

import org.battlebuggies.lorebound.exceptions.ArticleTypeNotFound;
import org.battlebuggies.lorebound.exceptions.CampaignNotFound;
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
    ArticleRepository articleRepository;

    @Mock
    CampaignRepository campaignRepository;

    @Mock
    TagRepository tagRepository;

    @Mock
    ArticleTypeRepository articleTypeRepository;

    @Mock
    TemplateFieldRepository templateFieldRepository;

    @InjectMocks
    ArticleService articleService;

    @Test
    void createArticle_shouldSaveArticleSuccessfully() {
        Campaign campaign = new Campaign();
        campaign.setId(1);

        ArticleType articleType = new ArticleType(1, "character", null, null);

        TemplateField templateField = new TemplateField(10, "Role");

        ArticleCreate request = new ArticleCreate(
                "Test Article",
                "https://example.com/image.jpg",
                "character",
                "Article body text",
                "Magic,Weapon",
                1,
                true,
                List.of(new FieldValueRequest(10, "Warrior"))
        );

        when(campaignRepository.findById(1)).thenReturn(Optional.of(campaign));
        when(articleTypeRepository.findByTypeIgnoreCase("character")).thenReturn(Optional.of(articleType));
        when(templateFieldRepository.findById(10)).thenReturn(Optional.of(templateField));
        when(articleRepository.save(any(Article.class))).thenAnswer(invocation -> {
            Article a = invocation.getArgument(0);
            a.setId(42);
            return a;
        });

        int resultId = articleService.createArticle(request);

        assertEquals(42, resultId);

        ArgumentCaptor<Article> captor = ArgumentCaptor.forClass(Article.class);
        verify(articleRepository).save(captor.capture());

        Article savedArticle = captor.getValue();
        assertEquals(request.title(), savedArticle.getTitle());
        assertEquals(request.imgPath(), savedArticle.getImgPath());
        assertEquals(request.body(), savedArticle.getBody());
        assertEquals(campaign, savedArticle.getCampaign());
        assertEquals(articleType, savedArticle.getArticleType());
        assertEquals(2, savedArticle.getTags().size());
        assertTrue(savedArticle.isStatus());
        assertEquals(1, savedArticle.getFields().size());
        assertEquals("Warrior", savedArticle.getFields().get(0).getValue());
        assertEquals(templateField, savedArticle.getFields().get(0).getTemplateField());

        verify(tagRepository, times(2)).save(any(Tag.class));
    }

    @Test
    void createArticle_shouldThrowCampaignNotFound_whenCampaignDoesNotExist() {
        ArticleCreate request = new ArticleCreate(
                "Test Article",
                "https://example.com/image.jpg",
                "character",
                "Article body",
                "Magic",
                99,
                true,
                List.of()
        );

        when(campaignRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(CampaignNotFound.class, () -> articleService.createArticle(request));
        verify(articleRepository, never()).save(any());
    }

    @Test
    void createArticle_shouldThrowArticleTypeNotFound_whenArticleTypeDoesNotExist() {
        Campaign campaign = new Campaign();
        campaign.setId(1);

        ArticleCreate request = new ArticleCreate(
                "Test Article",
                "https://example.com/image.jpg",
                "unknown-type",
                "Article body",
                "Magic",
                1,
                true,
                List.of()
        );

        when(campaignRepository.findById(1)).thenReturn(Optional.of(campaign));
        when(articleTypeRepository.findByTypeIgnoreCase("unknown-type")).thenReturn(Optional.empty());

        assertThrows(ArticleTypeNotFound.class, () -> articleService.createArticle(request));
        verify(articleRepository, never()).save(any());
    }

    @Test
    void getArticle_shouldReturnArticleResponse_whenArticleExists() {
        Campaign campaign = new Campaign();
        campaign.setId(1);

        ArticleType articleType = new ArticleType(1, "character", null, null);

        TemplateField templateField = new TemplateField(10, "Role");
        FieldValue fieldValue = new FieldValue(1, "Warrior", templateField, null);

        Tag tag = new Tag("Magic");

        Article article = new Article();
        article.setId(1);
        article.setTitle("Paladin");
        article.setBody("A holy warrior");
        article.setImgPath("https://example.com/paladin.png");
        article.setStatus(true);
        article.setCampaign(campaign);
        article.setType(articleType);
        article.setTags(Set.of(tag));
        article.setFields(List.of(fieldValue));

        when(articleRepository.findById(1)).thenReturn(Optional.of(article));

        ArticleResponse response = articleService.getArticle(1);

        assertNotNull(response);
        assertEquals(1, response.id());
        assertEquals(1, response.campaignId());
        assertEquals("character", response.type());
        assertEquals("Paladin", response.title());
        assertEquals("A holy warrior", response.body());
        assertEquals("https://example.com/paladin.png", response.imgPath());
        assertTrue(response.isPublished());
        assertTrue(response.tags().contains("Magic"));
        assertEquals(1, response.fields().size());
        assertEquals(10, response.fields().get(0).templateFieldId());
        assertEquals("Role", response.fields().get(0).title());
        assertEquals("Warrior", response.fields().get(0).value());
    }

    @Test
    void getArticle_shouldThrowResponseStatusException_whenArticleDoesNotExist() {
        when(articleRepository.findById(99)).thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> articleService.getArticle(99)
        );

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
        assertEquals("Article not found", exception.getReason());
    }

    @Test
    void updateArticle_shouldUpdateFieldsAndSave_whenArticleExists() {
        TemplateField templateField = new TemplateField(10, "Role");
        FieldValue fieldValue = new FieldValue(1, "Warrior", templateField, null);

        Article article = new Article();
        article.setId(1);
        article.setTitle("Old Title");
        article.setBody("Old Body");
        article.setImgPath("https://example.com/old.png");
        article.setStatus(false);
        article.setFields(new ArrayList<>(List.of(fieldValue)));
        article.setTags(new HashSet<>());

        when(articleRepository.findById(1)).thenReturn(Optional.of(article));
        when(tagRepository.findByTitleIgnoreCase("Magic")).thenReturn(List.of(new Tag("Magic")));

        ArticleEdit editRequest = new ArticleEdit(
                "New Title",
                "New Body",
                "https://example.com/new.png",
                true,
                Set.of("Magic"),
                List.of(new FieldValueRequest(10, "Arch-Mage"))
        );

        articleService.updateArticle(1, editRequest);

        assertEquals("New Title", article.getTitle());
        assertEquals("New Body", article.getBody());
        assertEquals("https://example.com/new.png", article.getImgPath());
        assertTrue(article.isStatus());
        assertEquals("Arch-Mage", fieldValue.getValue());
        assertEquals(1, article.getTags().size());

        verify(articleRepository).save(article);
    }

    @Test
    void updateArticle_shouldThrowResponseStatusException_whenArticleDoesNotExist() {
        when(articleRepository.findById(99)).thenReturn(Optional.empty());

        ArticleEdit editRequest = new ArticleEdit(
                "Title", "Body", "img", true, Set.of(), List.of()
        );

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> articleService.updateArticle(99, editRequest)
        );

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
        verify(articleRepository, never()).save(any());
    }

    @Test
    void getTemplateFields_shouldReturnTemplateFields_whenTypeExists() {
        TemplateField field1 = new TemplateField(1, "Name");
        TemplateField field2 = new TemplateField(2, "Class");

        ArticleType articleType = new ArticleType();
        articleType.setFields(Set.of(field1, field2));

        when(articleTypeRepository.findByTypeIgnoreCase("character")).thenReturn(Optional.of(articleType));

        List<TemplateFieldResponse> result = articleService.getTemplateFields("character");

        assertEquals(2, result.size());
        assertTrue(result.stream().anyMatch(f -> f.title().equals("Name")));
        assertTrue(result.stream().anyMatch(f -> f.title().equals("Class")));
    }

    @Test
    void getTemplateFields_shouldThrowArticleTypeNotFound_whenTypeDoesNotExist() {
        when(articleTypeRepository.findByTypeIgnoreCase("unknown")).thenReturn(Optional.empty());

        assertThrows(ArticleTypeNotFound.class, () -> articleService.getTemplateFields("unknown"));
    }

    @Test
    void deleteArticle_shouldCallRepositoryDeleteById() {
        articleService.deleteArticle(42);

        verify(articleRepository).deleteById(42);
    }
}
