package org.battlebuggies.lorebound.service;

import org.battlebuggies.lorebound.dto.ArticleCardDTO;
import org.battlebuggies.lorebound.dto.FilterOptionsDTO;
import org.battlebuggies.lorebound.repository.ArticleRepository;
import org.battlebuggies.lorebound.repository.ArticleTypeRepository;
import org.battlebuggies.lorebound.repository.TagRepository;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.util.stream.Collectors.toList;

@Service
public class ArticleService {

    private final ArticleRepository articleRepository;

    private final ArticleTypeRepository articleTypeRepository;
    private final TagRepository tagRepository;

    public ArticleService(ArticleRepository articleRepository,
                          ArticleTypeRepository articleTypeRepository,
                          TagRepository tagRepository) {
        this.articleRepository = articleRepository;
        this.articleTypeRepository = articleTypeRepository;
        this.tagRepository = tagRepository;
    }


    public List<ArticleCardDTO> getAllArticles(int campaignId, Integer typeId, List<Integer> tagIds) {
        boolean noTags = tagIds == null || tagIds.isEmpty();
        List<Integer> ids = noTags ? List.of(-1) : tagIds; // placeholder so the list is never empty

        return articleRepository.filter(campaignId, typeId, noTags, ids)
                .stream()
                .map(ArticleCardDTO::translate)
                .toList();
    }

    public FilterOptionsDTO getFilterOptions() {
        var types = articleTypeRepository.findAll().stream()
                .map(type -> new FilterOptionsDTO.Option(type.getId(), type.getType()))
                .toList();
        var tags = tagRepository.findAll().stream()
                .map(tag -> new FilterOptionsDTO.Option(tag.getId(), tag.getTitle()))
                .toList();
        return new FilterOptionsDTO(types, tags);
    }
}
