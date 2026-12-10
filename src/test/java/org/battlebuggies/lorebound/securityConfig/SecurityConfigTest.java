package org.battlebuggies.lorebound.securityConfig;

import org.battlebuggies.lorebound.repository.UserRepository;
import org.battlebuggies.lorebound.service.CampaignService;
import org.battlebuggies.lorebound.controller.CampaignRestController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CampaignRestController.class)
@Import(SecurityConfig.class)
class SecurityConfigTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CampaignService campaignService;

    @MockitoBean
    private UserRepository userRepository;

    @Test
    void canViewCampaigns_WhenNotLoggedIn() throws Exception {
        mockMvc.perform(get("/campaign"))
                .andExpect(status().isOk());
    }

    @Test
    void cantCreateCampaign_WhenNotLoggedIn() throws Exception {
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
                .andExpect(status().isForbidden());
    }


    @Test
    void canCreateCampaign_WhenLoggedIn() throws Exception {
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
    @WithMockUser
    void createCampaign_Requires_CSRFTOKEN() throws Exception {
        mockMvc.perform(post("/campaign")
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
    void canUpdateCampaign_WhenLoggedIn() throws Exception {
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
    @WithMockUser
    void canDeleteCampaign_WhenLoggedIn() throws Exception {
        mockMvc.perform(delete("/campaign/delete/1")
                        .with(user("admin"))
                        .with(csrf()))
                .andExpect(status().isNoContent());
    }

    @Test
    void cantDeleteCampaign_WhenNotLoggedIn() throws Exception {
        mockMvc.perform(delete("/campaign/delete/1")
                        .with(csrf()))
                .andExpect(status().isForbidden());
    }
}