package org.battlebuggies.lorebound.model.dto;

import org.battlebuggies.lorebound.model.Tag;

import java.util.Set;

public record ArticleCreate(String title, String imgPath, String type, String tags, int campaignId, boolean isPublished) {
}
