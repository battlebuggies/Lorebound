package org.battlebuggies.lorebound.model.dto;

import org.battlebuggies.lorebound.model.Tag;

import java.util.List;
import java.util.Set;

public record ArticleCreate(String title, String imgPath, String type, String body, String tags, int campaignId, boolean isPublished, List<String> fields) {
}
