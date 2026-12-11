import {createGridArticle} from "./article-card.js";
import {apiGet} from "../../../api.js";

export async function getArticleGrid(campaignId, query) {
    const result = await apiGet(`campaign/${campaignId}/articles?${query}`);

    return {
        html: result.content.length
            ? createGridArticle(result.content, campaignId)
            : "<p>No articles match the filter.</p>",
        page: result.page,
        totalPages: result.totalPages
    };
}