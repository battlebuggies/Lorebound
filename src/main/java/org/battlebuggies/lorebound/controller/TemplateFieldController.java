package org.battlebuggies.lorebound.controller;

import org.battlebuggies.lorebound.model.dto.TemplateFieldResponse;
import org.battlebuggies.lorebound.service.TemplateFieldService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:63342")
public class TemplateFieldController {

    private final TemplateFieldService templateFieldService;

    public TemplateFieldController(TemplateFieldService templateFieldService) {
        this.templateFieldService = templateFieldService;
    }

    @GetMapping("/article-types/{type}/fields")
    public List<TemplateFieldResponse> getTemplateFields(
            @PathVariable String type
    ) {
        return templateFieldService.getTemplateFields(type);
    }
}
