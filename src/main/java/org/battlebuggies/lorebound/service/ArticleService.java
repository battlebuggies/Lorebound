package org.battlebuggies.lorebound.service;

import org.battlebuggies.lorebound.dto.ArticleCardDTO;
import org.battlebuggies.lorebound.repository.ArticleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.util.stream.Collectors.toList;

@Service
public class ArticleService {

    private final ArticleRepository articleRepository;

    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }



    public List<ArticleCardDTO> getAllArticles(int campaignId){
        return articleRepository.findAllByCampaignId(campaignId)
                .stream()
                .map(ArticleCardDTO::translate)
                .toList();
    }
}
