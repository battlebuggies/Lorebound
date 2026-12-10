import {createGridArticle} from "./article-card.js";
import {apiGet} from "../../../api.js";

export async function getArticleGrid(campaignId, query) {
    const articles = await apiGet(`campaign/${campaignId}/articles?${query}`);

    return articles.length
        ? createGridArticle(articles, campaignId)
        : "<p>No articles match the filter.</p>";

}