package org.battlebuggies.lorebound.service;

import org.battlebuggies.lorebound.exceptions.ArticleTypeNotFound;
import org.battlebuggies.lorebound.model.ArticleType;
import org.battlebuggies.lorebound.model.TemplateField;
import org.battlebuggies.lorebound.model.dto.TemplateFieldResponse;
import org.battlebuggies.lorebound.repository.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ArticleTypeServiceTest {

    @Mock
    ArticleTypeRepository articleTypeRepository;

    @InjectMocks
    ArticleTypeService articleTypeService;

    @Test
    void getTemplateFields_shouldReturnTemplateFields_whenTypeExists() {
        TemplateField field1 = new TemplateField(1, "Name");
        TemplateField field2 = new TemplateField(2, "Class");

        ArticleType articleType = new ArticleType();
        articleType.setFields(Set.of(field1, field2));

        when(articleTypeRepository.findByTypeIgnoreCase("character")).thenReturn(Optional.of(articleType));

        List<TemplateFieldResponse> result = articleTypeService.getTemplateFields("character");

        assertEquals(2, result.size());
        assertTrue(result.stream().anyMatch(f -> f.title().equals("Name")));
        assertTrue(result.stream().anyMatch(f -> f.title().equals("Class")));
    }

    @Test
    void getTemplateFields_shouldThrowArticleTypeNotFound_whenTypeDoesNotExist() {
        when(articleTypeRepository.findByTypeIgnoreCase("unknown")).thenReturn(Optional.empty());

        assertThrows(ArticleTypeNotFound.class, () -> articleTypeService.getTemplateFields("unknown"));
    }
}