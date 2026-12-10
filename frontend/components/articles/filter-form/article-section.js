import {apiGet} from "../../../api.js";
import {createFilterForm} from "./article-filter.js";
import {getArticleGrid} from "./article-card-collector.js";

// Component: article cards (left) + filter panel (right) for one campaign.
// Use it on the campaign page: showArticleSection(campaignId, element)
export async function showArticleSection(campaignId, container) {
    let options;
    try {
        options = await apiGet(`campaign/${campaignId}/article-filters`);
    } catch (err) {
        console.error(err);
        container.innerHTML = "<p>Could not load articles.</p>";
        return;
    }

        if (options.types.length === 0 && options.tags.length === 0) {
            container.innerHTML = "<p>This campaign has no articles yet.</p>";
            return;
        }


    container.innerHTML = `
        <div class="article-section">
            <div class="article-results"></div>
            ${createFilterForm(options)}
        </div>
    `;

    const form = container.querySelector("#filter-form");
    const results = container.querySelector(".article-results");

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