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



    public List<ArticleCardDTO> getAllArticles(int campaignId, Integer typeId, List<Integer> tagIds) {
        boolean noTags = tagIds == null || tagIds.isEmpty();
        List<Integer> ids = noTags ? List.of(-1) : tagIds; // placeholder so the list is never empty

        return articleRepository.filter(campaignId, typeId, noTags, ids)
                .stream()
                .map(ArticleCardDTO::translate)
                .toList();
    }
}
