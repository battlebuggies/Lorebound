package org.battlebuggies.lorebound.controller;

import org.battlebuggies.lorebound.model.dto.ArticleCreate;
import org.battlebuggies.lorebound.model.dto.ArticleEdit;
import org.battlebuggies.lorebound.model.dto.ArticleResponse;
import org.battlebuggies.lorebound.model.dto.FieldValueRequest;
import org.battlebuggies.lorebound.model.dto.FieldValueResponse;
import org.battlebuggies.lorebound.model.dto.TemplateFieldResponse;
import org.battlebuggies.lorebound.service.ArticleService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Set;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ArticleController.class)
class ArticleControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private ArticleService articleService;

    @Test
    void createArticle_shouldReturnCreatedStatusAndId() throws Exception {
        when(articleService.createArticle(any(ArticleCreate.class))).thenReturn(42);

        ArticleCreate request = new ArticleCreate(
                "Hero of Oakvale",
                "https://example.com/hero.png",
                "character",
                "Story of the hero",
                "hero,fable",
                1,
                true,
                List.of()
        );

        mockMvc.perform(post("/create-article")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(content().string("42"));
    }

    @Test
    void getArticle_shouldReturnArticleResponse_whenArticleExists() throws Exception {
        ArticleResponse response = new ArticleResponse(
                1,
                2,
                "character",
                "Hero of Oakvale",
                "Story of the hero",
                "https://example.com/hero.png",
                true,
                Set.of("hero", "fable"),
                List.of(new FieldValueResponse(10, "Role", "Fighter"))
        );

        when(articleService.getArticle(1)).thenReturn(response);

        mockMvc.perform(get("/article/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.campaignId").value(2))
                .andExpect(jsonPath("$.type").value("character"))
                .andExpect(jsonPath("$.title").value("Hero of Oakvale"))
                .andExpect(jsonPath("$.body").value("Story of the hero"))
                .andExpect(jsonPath("$.imgPath").value("https://example.com/hero.png"))
                .andExpect(jsonPath("$.isPublished").value(true))
                .andExpect(jsonPath("$.fields[0].templateFieldId").value(10))
                .andExpect(jsonPath("$.fields[0].title").value("Role"))
                .andExpect(jsonPath("$.fields[0].value").value("Fighter"));

        verify(articleService).getArticle(1);
    }

    @Test
    void getArticle_shouldReturnNotFound_whenArticleDoesNotExist() throws Exception {
        when(articleService.getArticle(99))
                .thenThrow(new ResponseStatusException(HttpStatus.NOT_FOUND, "Article not found"));

        mockMvc.perform(get("/article/99"))
                .andExpect(status().isNotFound());

        verify(articleService).getArticle(99);
    }

    @Test
    void updateArticle_shouldReturnNoContent_whenValid() throws Exception {
        ArticleEdit editRequest = new ArticleEdit(
                "Updated Hero",
                "Updated story",
                "https://example.com/newhero.png",
                true,
                Set.of("hero", "veteran"),
                List.of(new FieldValueRequest(10, "Champion"))
        );

        mockMvc.perform(put("/article/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(editRequest)))
                .andExpect(status().isNoContent());

        verify(articleService).updateArticle(eq(1), any(ArticleEdit.class));
    }

    @Test
    void deleteArticle_shouldReturnNoContent() throws Exception {
        mockMvc.perform(delete("/delete/article/1"))
                .andExpect(status().isNoContent());

        verify(articleService).deleteArticle(1);
    }
}
