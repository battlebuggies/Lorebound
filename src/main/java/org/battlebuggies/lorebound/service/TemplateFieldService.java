package org.battlebuggies.lorebound.service;

import jakarta.transaction.Transactional;
import org.battlebuggies.lorebound.exceptions.ArticleTypeNotFound;
import org.battlebuggies.lorebound.model.ArticleType;
import org.battlebuggies.lorebound.model.TemplateField;
import org.battlebuggies.lorebound.model.dto.TemplateFieldResponse;
import org.battlebuggies.lorebound.repository.TemplateFieldRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TemplateFieldService {

    private final TemplateFieldRepository templateFieldRepository;

    public TemplateFieldService(TemplateFieldRepository templateFieldRepository) {
        this.templateFieldRepository = templateFieldRepository;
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
