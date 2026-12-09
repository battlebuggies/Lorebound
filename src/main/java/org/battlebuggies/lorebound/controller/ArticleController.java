package org.battlebuggies.lorebound.controller;

import org.battlebuggies.lorebound.dto.ArticleCardDTO;
import org.battlebuggies.lorebound.dto.FilterOptionsDTO;
import org.battlebuggies.lorebound.model.Article;
import org.battlebuggies.lorebound.service.ArticleService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.logging.Filter;

@RestController
@RequestMapping("/article")
@CrossOrigin(origins = "*")

public class ArticleController {

    ArticleService articleService;

    public ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }

//    @GetMapping("/{id}")
//    public List<ArticleCardDTO> getAllArticleCards (@PathVariable int id){
//        return articleService.getAllArticles(id);
//    }

    @GetMapping("/{id}")
    public List<ArticleCardDTO> getAllArticleCards(
            @PathVariable int id,
            @RequestParam(required = false) Integer typeId,
            @RequestParam(required = false) List<Integer> tagIds) {
        return articleService.getAllArticles(id, typeId, tagIds);
    }

    @GetMapping("/filters")
    public FilterOptionsDTO getFilterOptions(){
        return articleService.getFilterOptions();
    }

}
