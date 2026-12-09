import {apiGet} from "../../../api.js";
import {createFilterForm} from "./article-filter.js";
import {getArticleGrid} from "./article-card-collector.js";

// Router view for #/articles?campaignId=1 - returns the HTML
export async function getArticleListPage() {
    const options = await apiGet("article/filters");

    return `
        <h1>Articles</h1>
        ${createFilterForm(options)}
        <div id="article-results"></div>
    `;
}

// Called by the router after the HTML is on the page
export async function setupArticleList(params) {
    const campaignId = params.get("campaignId") ?? 1;
    const form = document.getElementById("filter-form");
    const results = document.getElementById("article-results");

    async function showArticles() {
        // becomes e.g. typeId=1&tagIds=1&tagIds=3
        const query = new URLSearchParams(new FormData(form));
        try {
            results.innerHTML = await getArticleGrid(campaignId, query);
        } catch (err) {
            console.error(err);
            results.innerHTML = "<p>Could not load articles.</p>";
        }
    }

    form.addEventListener("change", showArticles);
    await showArticles();
}