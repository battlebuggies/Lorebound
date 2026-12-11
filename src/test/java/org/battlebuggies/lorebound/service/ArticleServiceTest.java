package org.battlebuggies.lorebound.service;

import org.battlebuggies.lorebound.dto.ArticleCardDTO;
import org.battlebuggies.lorebound.dto.FilterOptionsDTO;
import org.battlebuggies.lorebound.dto.PageResponse;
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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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

    // ---------- helpers for the filter tests ----------

    // CLAUDE's running tests

    private ArticleType type(int id, String name) {
        return new ArticleType(id, name, new ArrayList<>(), new HashSet<>());
    }

    private Tag tag(int id, String title) {
        return new Tag(id, new HashSet<>(), title);
    }

    private Article article(int id, String title, ArticleType type, Tag... tags) {
        return new Article(id, null, title, new HashSet<>(Arrays.asList(tags)),
                "body", "img-" + id + ".jpg", true, type, new ArrayList<>());
    }

    private Page<Article> emptyPage() {
        return new PageImpl<>(List.of(), PageRequest.of(0, 9), 0);
    }

    private void stubFilterReturning(Page<Article> page) {
        when(articleRepository.filter(anyInt(), any(), anyBoolean(), anyList(), anyBoolean(), any(Pageable.class)))
                .thenReturn(page);
    }

    // ---------- getAllArticles ----------

    @Test
    void getAllArticles_shouldReturnArticleCards_whenArticlesMatch() {

        Tag hostile = tag(1, "Hostile");
        Article boneReaper = article(7, "Bone Reaper", type(2, "Monster"), hostile);
        stubFilterReturning(new PageImpl<>(List.of(boneReaper), PageRequest.of(0, 9), 1));

        PageResponse<ArticleCardDTO> result = articleService.getAllArticles(1, 2, List.of(1), false, 0);

        assertEquals(1, result.content().size());
        ArticleCardDTO card = result.content().get(0);
        assertEquals(7, card.id());
        assertEquals("Bone Reaper", card.title());
        assertEquals("Monster", card.articleType());
        assertEquals("img-7.jpg", card.imgPath());
        assertEquals(List.of("Hostile"), card.tags());
    }

    @Test
    void getAllArticles_shouldReturnSortedTagTitles_whenArticleHasSeveralTags() {

        Article eldoria = article(3, "Eldoria", type(1, "Organization"),
                tag(1, "undead"), tag(2, "Hostile"), tag(3, "friendly"));
        stubFilterReturning(new PageImpl<>(List.of(eldoria), PageRequest.of(0, 9), 1));

        PageResponse<ArticleCardDTO> result = articleService.getAllArticles(1, null, null, false, 0);

        assertEquals(List.of("friendly", "Hostile", "undead"), result.content().get(0).tags());
    }

    @Test
    void getAllArticles_shouldReturnNoTags_whenArticleHasNoTags() {

        Article marcus = article(1, "Marcus Ironwood", type(1, "Item"));
        stubFilterReturning(new PageImpl<>(List.of(marcus), PageRequest.of(0, 9), 1));

        PageResponse<ArticleCardDTO> result = articleService.getAllArticles(1, null, null, false, 0);

        assertTrue(result.content().get(0).tags().isEmpty());
    }

    @Test
    void getAllArticles_shouldAskForPublishedArticles_whenDraftsIsNotTicked() {

        stubFilterReturning(emptyPage());

        articleService.getAllArticles(1, null, null, false, 0);

        verify(articleRepository).filter(eq(1), isNull(), eq(true), eq(List.of(-1)), eq(true), any(Pageable.class));
    }

    @Test
    void getAllArticles_shouldAskForDraftsOnly_whenDraftsIsTicked() {

        stubFilterReturning(emptyPage());

        articleService.getAllArticles(1, null, null, true, 0);

        verify(articleRepository).filter(eq(1), isNull(), eq(true), eq(List.of(-1)), eq(false), any(Pageable.class));
    }

    @Test
    void getAllArticles_shouldKeepOtherFilters_whenDraftsIsTicked() {

        stubFilterReturning(emptyPage());

        articleService.getAllArticles(1, 2, List.of(1, 5), true, 0);

        verify(articleRepository).filter(eq(1), eq(2), eq(false), eq(List.of(1, 5)), eq(false), any(Pageable.class));
    }

    @Test
    void getAllArticles_shouldReturnPageInfo_whenResultsSpanMultiplePages() {

        ArticleType champion = type(1, "Champion");
        List<Article> firstPage = new ArrayList<>();
        for (int i = 1; i <= 9; i++) {
            firstPage.add(article(i, "Champion " + i, champion));
        }
        stubFilterReturning(new PageImpl<>(firstPage, PageRequest.of(0, 9), 12));

        PageResponse<ArticleCardDTO> result = articleService.getAllArticles(3, null, null, false, 0);

        assertEquals(9, result.content().size());
        assertEquals(0, result.page());
        assertEquals(2, result.totalPages());
        assertEquals(12, result.totalElements());
    }

    @Test
    void getAllArticles_shouldReturnRemainingArticles_whenLastPageIsRequested() {

        ArticleType champion = type(1, "Champion");
        List<Article> lastPage = List.of(
                article(10, "Yasuo", champion),
                article(11, "Zed", champion),
                article(12, "Teemo", champion));
        stubFilterReturning(new PageImpl<>(lastPage, PageRequest.of(1, 9), 12));

        PageResponse<ArticleCardDTO> result = articleService.getAllArticles(3, null, null, false, 1);

        assertEquals(3, result.content().size());
        assertEquals(1, result.page());
        assertEquals(2, result.totalPages());
        assertEquals(12, result.totalElements());
    }

    @Test
    void getAllArticles_shouldReturnEmptyPage_whenNoArticlesMatch() {

        stubFilterReturning(emptyPage());

        PageResponse<ArticleCardDTO> result = articleService.getAllArticles(2, null, null, false, 0);

        assertTrue(result.content().isEmpty());
        assertEquals(0, result.totalPages());
        assertEquals(0, result.totalElements());
    }

    @Test
    void getAllArticles_shouldIgnoreTagFilter_whenTagIdsIsNull() {

        stubFilterReturning(emptyPage());

        articleService.getAllArticles(1, null, null, false, 0);

        verify(articleRepository).filter(eq(1), isNull(), eq(true), eq(List.of(-1)), eq(true), any(Pageable.class));
    }

    @Test
    void getAllArticles_shouldIgnoreTagFilter_whenTagIdsIsEmpty() {

        stubFilterReturning(emptyPage());

        articleService.getAllArticles(1, null, List.of(), false, 0);

        verify(articleRepository).filter(eq(1), isNull(), eq(true), eq(List.of(-1)), eq(true), any(Pageable.class));
    }

    @Test
    void getAllArticles_shouldFilterOnTypeAndTags_whenBothAreSelected() {

        stubFilterReturning(emptyPage());

        articleService.getAllArticles(1, 2, List.of(1, 5), false, 0);

        verify(articleRepository).filter(eq(1), eq(2), eq(false), eq(List.of(1, 5)), eq(true), any(Pageable.class));
    }

    @Test
    void getAllArticles_shouldRequestNineArticlesPerPage_whenPageIsGiven() {

        stubFilterReturning(emptyPage());

        articleService.getAllArticles(1, null, null, false, 2);

        ArgumentCaptor<Pageable> pageable = ArgumentCaptor.forClass(Pageable.class);
        verify(articleRepository).filter(anyInt(), any(), anyBoolean(), anyList(), anyBoolean(), pageable.capture());
        assertEquals(2, pageable.getValue().getPageNumber());
        assertEquals(9, pageable.getValue().getPageSize());
    }

    @Test
    void getAllArticles_shouldSortByTitleThenId_whenPageIsRequested() {

        stubFilterReturning(emptyPage());

        articleService.getAllArticles(1, null, null, false, 0);

        ArgumentCaptor<Pageable> pageable = ArgumentCaptor.forClass(Pageable.class);
        verify(articleRepository).filter(anyInt(), any(), anyBoolean(), anyList(), anyBoolean(), pageable.capture());
        Sort sort = pageable.getValue().getSort();
        assertEquals(Sort.Direction.ASC, sort.getOrderFor("title").getDirection());
        assertNotNull(sort.getOrderFor("id"));
    }

    @Test
    void getAllArticles_shouldFallBackToFirstPage_whenPageIsNegative() {

        stubFilterReturning(emptyPage());

        articleService.getAllArticles(1, null, null, false, -3);

        ArgumentCaptor<Pageable> pageable = ArgumentCaptor.forClass(Pageable.class);
        verify(articleRepository).filter(anyInt(), any(), anyBoolean(), anyList(), anyBoolean(), pageable.capture());
        assertEquals(0, pageable.getValue().getPageNumber());
    }

    // ---------- getFilterOptions ----------

    @Test
    void getFilterOptions_shouldReturnTypesAndTags_whenCampaignHasArticles() {

        when(articleRepository.findTypesInCampaign(1))
                .thenReturn(List.of(type(2, "Monster")));
        when(articleRepository.findTagsInCampaign(1))
                .thenReturn(List.of(tag(5, "Undead")));

        FilterOptionsDTO options = articleService.getFilterOptions(1);

        assertEquals(1, options.types().size());
        assertEquals(2, options.types().get(0).id());
        assertEquals("Monster", options.types().get(0).title());
        assertEquals(1, options.tags().size());
        assertEquals(5, options.tags().get(0).id());
        assertEquals("Undead", options.tags().get(0).title());
    }

    @Test
    void getFilterOptions_shouldSortOptionsAlphabetically_whenReturnedUnsorted() {

        when(articleRepository.findTypesInCampaign(1))
                .thenReturn(List.of(type(1, "monster"), type(2, "Item"), type(3, "Organization")));
        when(articleRepository.findTagsInCampaign(1))
                .thenReturn(List.of(tag(1, "undead"), tag(2, "Hostile"), tag(3, "friendly")));

        FilterOptionsDTO options = articleService.getFilterOptions(1);

        assertEquals(List.of("Item", "monster", "Organization"),
                options.types().stream().map(FilterOptionsDTO.Option::title).toList());
        assertEquals(List.of("friendly", "Hostile", "undead"),
                options.tags().stream().map(FilterOptionsDTO.Option::title).toList());
    }

    @Test
    void getFilterOptions_shouldReturnEmptyLists_whenCampaignHasNoArticles() {

        when(articleRepository.findTypesInCampaign(2)).thenReturn(List.of());
        when(articleRepository.findTagsInCampaign(2)).thenReturn(List.of());

        FilterOptionsDTO options = articleService.getFilterOptions(2);

        assertTrue(options.types().isEmpty());
        assertTrue(options.tags().isEmpty());
    }
}