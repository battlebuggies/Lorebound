package org.battlebuggies.lorebound.controller;

import org.battlebuggies.lorebound.dto.ArticleCardDTO;
import org.battlebuggies.lorebound.dto.FilterOptionsDTO;
import org.battlebuggies.lorebound.dto.PageResponse;
import org.battlebuggies.lorebound.model.dto.ArticleCreate;
import org.battlebuggies.lorebound.model.dto.ArticleEdit;
import org.battlebuggies.lorebound.model.dto.ArticleResponse;
import org.battlebuggies.lorebound.service.ArticleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:63342")
public class ArticleController {

    private final ArticleService articleService;

    public ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }

    @PostMapping("/create-article")
    public ResponseEntity<Integer> createArticle(@RequestBody ArticleCreate articleRequest) {
        int articleID = articleService.createArticle(articleRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(articleID);
    }

    @GetMapping("/article/{id}")
    public ResponseEntity<ArticleResponse> getArticle(@PathVariable int id) {
        ArticleResponse article = articleService.getArticle(id);
        return ResponseEntity.ok(article);
    }

    @GetMapping("/articleLinks/{id}")
    public ResponseEntity<ArticleResponse> getArticleWithLinks(@PathVariable int id) {
        ArticleResponse article = articleService.getArticleWithLinks(id);
        return ResponseEntity.ok(article);
    }

    @PutMapping("/article/{id}")
    public ResponseEntity<Void> updateArticle(@PathVariable int id, @RequestBody ArticleEdit request) {
        articleService.updateArticle(id, request);
        return ResponseEntity.noContent().build(); // This returns 204 on success
    }

    @DeleteMapping("/delete/article/{id}")
    public ResponseEntity<Void> deleteArticle(@PathVariable int id) {
        articleService.deleteArticle(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/campaign/{campaignId}/articles")
    public PageResponse<ArticleCardDTO> getAllArticleCards(
            @PathVariable int campaignId,
            @RequestParam(required = false) Integer typeId,
            @RequestParam(required = false) List<Integer> tagIds,
            @RequestParam(defaultValue = "false") boolean drafts,
            @RequestParam(defaultValue = "0") int page) {
        return articleService.getAllArticles(campaignId, typeId, tagIds, drafts, page);
    }

    @GetMapping("/campaign/{campaignId}/article-filters")
    public FilterOptionsDTO getFilterOptions(@PathVariable int campaignId) {
        return articleService.getFilterOptions(campaignId);
    }


}

