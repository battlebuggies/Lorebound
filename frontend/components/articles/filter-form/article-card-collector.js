import {createGridArticle} from "./article-card.js";
import {apiGet} from "../../../api.js";

export async function getArticlePage(campaignId, query) {
    const articles = await apiGet(`article/${campaignId}/article/?${query}`);

    return articles.length
        ? createGridArticle(articles)
        : "<p>No articles match the filter.</p>";

}