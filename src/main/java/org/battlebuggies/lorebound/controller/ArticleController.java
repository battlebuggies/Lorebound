package org.battlebuggies.lorebound.controller;

import org.battlebuggies.lorebound.model.dto.ArticleCreate;
import org.battlebuggies.lorebound.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ArticleController {

    @Autowired
    private ArticleService articleService;

    @PostMapping("/create-article")
    public void createArticle(ArticleCreate articleRequest) {
        articleService.createArticle(articleRequest);
    }
}
