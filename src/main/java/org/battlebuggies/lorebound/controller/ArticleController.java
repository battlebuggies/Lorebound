package org.battlebuggies.lorebound.controller;

import org.battlebuggies.lorebound.model.Article;
import org.battlebuggies.lorebound.model.dto.ArticleCreate;
import org.battlebuggies.lorebound.model.dto.ArticleEdit;
import org.battlebuggies.lorebound.model.dto.ArticleResponse;
import org.battlebuggies.lorebound.model.dto.TemplateFieldResponse;
import org.battlebuggies.lorebound.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:63342")
public class ArticleController {

    @Autowired
    private ArticleService articleService;

    @PostMapping("/create-article")
    public ResponseEntity<Integer> createArticle(ArticleCreate articleRequest) {
        int articleID = articleService.createArticle(articleRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(articleID);
    }

    @GetMapping("/article/{id}")
    public ResponseEntity<ArticleResponse> getArticle(@PathVariable int id) {
        ArticleResponse article = articleService.getArticle(id);
        return ResponseEntity.ok(article);
    }

    @PutMapping("/article/{id}")
    public ResponseEntity<Void> updateArticle(@PathVariable int id, @RequestBody ArticleEdit request){
        articleService.updateArticle(id, request);
        return ResponseEntity.noContent().build(); // This returns 204 on success
    }

    @GetMapping("/article-types/{type}/fields")
    public List<TemplateFieldResponse> getTemplateFields(
            @PathVariable String type
    ) {
        return articleService.getTemplateFields(type);
    }

    @DeleteMapping("/delete/article/{id}")
    public ResponseEntity<Void> deleteArticle(@PathVariable int id) {


        articleService.deleteArticle(id);

        return ResponseEntity.noContent().build();
    }

}

