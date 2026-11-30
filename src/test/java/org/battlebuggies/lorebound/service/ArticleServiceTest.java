package org.battlebuggies.lorebound.service;

import org.battlebuggies.lorebound.model.Article;
import org.battlebuggies.lorebound.model.Campaign;
import org.battlebuggies.lorebound.model.Tag;
import org.battlebuggies.lorebound.model.dto.ArticleCreate;
import org.battlebuggies.lorebound.repository.ArticleRepository;
import org.battlebuggies.lorebound.repository.CampaignRepository;
import org.battlebuggies.lorebound.repository.TagRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ArticleServiceTest {

    @Mock
    ArticleRepository articleRepository;

    @Mock
    CampaignRepository campaignRepository;

    @Mock
    TagRepository tagRepository;

    @InjectMocks
    ArticleService articleService;

    @Test
    void createArticle_shouldSaveArticleSuccessfully() {

        // Arrange
        Campaign campaign = new Campaign();

        ArticleCreate request = new ArticleCreate(
                "Test Article",
                "https://example.com/image.jpg",
                "organization",
                "Magic,Weapon",
                1,
                true
        );

        when(campaignRepository.findById(1))
                .thenReturn(Optional.of(campaign));

        // Act
        articleService.createArticle(request);

        // Assert
        ArgumentCaptor<Article> captor =
                ArgumentCaptor.forClass(Article.class);

        verify(articleRepository).save(captor.capture());

        Article savedArticle = captor.getValue();

        assertEquals(request.title(), savedArticle.getTitle());
        assertEquals(request.imgPath(), savedArticle.getImgPath());
        assertEquals(campaign, savedArticle.getCampaign());
        assertEquals(2, savedArticle.getTags().size());
        assertTrue(savedArticle.isStatus());

        verify(tagRepository, times(2)).save(any(Tag.class));
    }
}