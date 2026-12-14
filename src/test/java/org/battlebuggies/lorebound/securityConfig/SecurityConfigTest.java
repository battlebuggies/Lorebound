package org.battlebuggies.lorebound.securityConfig;

import org.battlebuggies.lorebound.controller.ArticleController;
import org.battlebuggies.lorebound.repository.UserRepository;
import org.battlebuggies.lorebound.service.ArticleService;
import org.battlebuggies.lorebound.service.CampaignService;
import org.battlebuggies.lorebound.controller.CampaignRestController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest({CampaignRestController.class, ArticleController.class})
@Import(SecurityConfig.class)
class SecurityConfigTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CampaignService campaignService;

    @MockitoBean
    private ArticleService articleService;

    @MockitoBean
    private UserRepository userRepository;

    @Test
    void canViewCampaigns_WhenNot_LoggedIn() throws Exception {
        mockMvc.perform(get("/campaign"))
                .andExpect(status().isOk());
    }

    @Test
    void cantCreateCampaign_WhenNot_LoggedIn() throws Exception {
        mockMvc.perform(post("/campaign")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "title": "Test Campaign",
                                    "description": "Test description",
                                    "bannerPath": "test.png"
                                }
                                """)
                        .with(csrf()))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void canCreateCampaign_When_LoggedIn() throws Exception {
        mockMvc.perform(post("/campaign")
                        .with(user("admin"))
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(("""
                                {
                                    "title": "Test Campaign",
                                    "description": "Test description",
                                    "bannerPath": "test.png"
                                }
                                """)))
                .andExpect(status().isCreated());
    }

    @Test
    void createCampaign_Requires_CSRFTOKEN() throws Exception {
        mockMvc.perform(post("/campaign")
                        .with(user("admin"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "title": "Test Campaign",
                                    "description": "Test description",
                                    "bannerPath": "test.png"
                                }
                                """))
                .andExpect(status().isForbidden());
    }

    @Test
    void canUpdateCampaign_When_LoggedIn() throws Exception {
        mockMvc.perform(put("/campaign/1")
                        .with(user("admin"))
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "title": "Updated Campaign",
                                    "description": "Updated description",
                                    "bannerPath": "updated.png"
                                }
                                """))
                .andExpect(status().isOk());
    }

    @Test
    void canDeleteCampaign_When_LoggedIn() throws Exception {
        mockMvc.perform(delete("/campaign/delete/1")
                        .with(user("admin"))
                        .with(csrf()))
                .andExpect(status().isNoContent());
    }

    @Test
    void cantDeleteCampaign_WhenNot_LoggedIn() throws Exception {
        mockMvc.perform(delete("/campaign/delete/1")
                        .with(csrf()))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void canViewArticles_WhenNot_LoggedIn() throws Exception {
        mockMvc.perform(get("/article/1"))
                .andExpect(status().isOk());
    }

    @Test
    void cantCreateArticle_WhenNot_LoggedIn() throws Exception {
        mockMvc.perform(post("/create-article")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "campaignId": 1,
                            "campaign": "TestCampaign",
                            "title": "Test Campaign",
                            "tags": "Test, For, Create, Article",
                            "body": "Test",
                            "imgPath": "test.png",
                            "isPublished": true,
                            "articleType": "Organisation",
                            "fields": [
                                {
                                    "templateFieldId": 1,
                                    "value": "TEST"
                                },
                                {
                                    "templateFieldId": 2,
                                    "value": "TEST"
                                }
                            ]
                        }
                        """)
                        .with(csrf()))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void canCreateArticle_When_LoggedIn() throws Exception {
        mockMvc.perform(post("/create-article")
                .with(user("admin"))
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                            "campaignId": 1,
                            "campaign": "TestCampaign",
                            "title": "Test Campaign",
                            "tags": "Test, For, Create, Article",
                            "body": "Test",
                            "imgPath": "test.png",
                            "isPublished": true,
                            "articleType": "Organisation",
                            "fields": [
                                {
                                    "templateFieldId": 1,
                                    "value": "TEST"
                                },
                                {
                                    "templateFieldId": 2,
                                    "value": "TEST"
                                }
                            ]
                        }
                        """))
                .andExpect(status().isCreated());
    }

    @Test
    void createArticle_Requires_CSRFTOKEN() throws Exception {
        mockMvc.perform(post("/create-article")
                        .with(user("admin"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "campaignId": 1,
                            "campaign": "TestCampaign",
                            "title": "Test Campaign",
                            "tags": "Test, For, Create, Article",
                            "body": "Test",
                            "imgPath": "test.png",
                            "isPublished": true,
                            "articleType": "Organisation",
                            "fields": [
                                {
                                    "templateFieldId": 1,
                                    "value": "TEST"
                                },
                                {
                                    "templateFieldId": 2,
                                    "value": "TEST"
                                }
                            ]
                        }
                        """))
                .andExpect(status().isForbidden());
    }

    @Test
    void canUpdateArticle_When_LoggedIn() throws Exception {
        mockMvc.perform(put("/article/1")
                        .with(user("admin"))
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "campaignId": 1,
                            "campaign": "Updated",
                            "title": "Update Test Campaign",
                            "tags": [
                            "Test, For, Update, Article"
                            ],
                            "body": "Test",
                            "imgPath": "test.png",
                            "isPublished": true,
                            "articleType": "Organisation",
                            "fields": [
                                {
                                    "templateFieldId": 1,
                                    "value": "TEST update"
                                },
                                {
                                    "templateFieldId": 2,
                                    "value": "TEST update"
                                }
                            ]
                        }
                        """))
                .andExpect(status().isNoContent());
    }

    @Test
    void canDeleteArticle_When_LoggedIn() throws Exception {
        mockMvc.perform(delete("/delete/article/1")
                        .with(user("admin"))
                        .with(csrf()))
                .andExpect(status().isNoContent());
    }

    @Test
    void cantDeleteArticle_WhenNot_LoggedIn() throws Exception {
        mockMvc.perform(delete("/delete/article/1")
                        .with(csrf()))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void unknownEndpoint_WhenNot_LoggedIn_isUnauthorized() throws Exception {
        mockMvc.perform(get("/some-new-endpoint"))
                .andExpect(status().isUnauthorized());
    }
}