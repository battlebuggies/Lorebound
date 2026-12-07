package org.battlebuggies.lorebound.service;

import jakarta.transaction.Transactional;
import org.battlebuggies.lorebound.exceptions.ArticleTypeNotFound;
import org.battlebuggies.lorebound.model.ArticleType;
import org.battlebuggies.lorebound.model.TemplateField;
import org.battlebuggies.lorebound.model.dto.TemplateFieldResponse;
import org.battlebuggies.lorebound.repository.ArticleTypeRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ArticleTypeService {

   private final ArticleTypeRepository articleTypeRepository;

    public ArticleTypeService(ArticleTypeRepository articleTypeRepository) {
        this.articleTypeRepository = articleTypeRepository;
    }

    @Transactional
    public List<TemplateFieldResponse> getTemplateFields(String type) {

        ArticleType articleType = articleTypeRepository
                .findByTypeIgnoreCase(type)
                .orElseThrow(() -> new ArticleTypeNotFound(
                        "Article type not found: " + type
                ));

        List<TemplateFieldResponse> fields = new ArrayList<>();

        for (TemplateField field : articleType.getFields()) {
            fields.add(new TemplateFieldResponse(
                    field.getId(),
                    field.getTitle()
            ));
        }

        return fields;
    }
}
