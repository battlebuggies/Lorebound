package org.battlebuggies.lorebound.controller;

import org.battlebuggies.lorebound.model.dto.TemplateFieldResponse;
import org.battlebuggies.lorebound.service.ArticleTypeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(ArticleTypeController.class)
class ArticleTypeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ArticleTypeService articleTypeService;


    @Test
    void getTemplateFields_shouldReturnTemplateFieldsList() throws Exception {
        List<TemplateFieldResponse> fields = List.of(
                new TemplateFieldResponse(1, "Role"),
                new TemplateFieldResponse(2, "Alignment")
        );

        when(articleTypeService.getTemplateFields("character")).thenReturn(fields);

        mockMvc.perform(get("/article-types/character/fields"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].title").value("Role"))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].title").value("Alignment"));

        verify(articleTypeService).getTemplateFields("character");
    }
}