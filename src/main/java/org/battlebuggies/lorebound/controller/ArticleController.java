package org.battlebuggies.lorebound.controller;

import org.battlebuggies.lorebound.model.dto.ArticleCreate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class ArticleController {

    @PostMapping("/create-article")
    public void createArticle(ArticleCreate articleRequest) {


    }
}
