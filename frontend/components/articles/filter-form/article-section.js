import {apiGet} from "../../../api.js";
import {createFilterForm} from "./article-filter.js";
import {getArticleGrid} from "./article-card-collector.js";
import {createPagination} from "./article-pagination.js";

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

    // The same bordered box is used whether the campaign has articles or not
    const hasNoArticles = options.types.length === 0 && options.tags.length === 0;

    container.innerHTML = `
        <div class="article-section">
            <div class="article-results">
                ${hasNoArticles
        ? `<p class="article-empty">This campaign has no articles yet.</p>`
        : `<div class="article-grid-area"></div>
                       <nav class="pagination" aria-label="Article pages"></nav>`}
            </div>
            ${createFilterForm(options)}
        </div>
    `;

    if (hasNoArticles) {
        return;
    }

    const form = container.querySelector("#filter-form");
    const gridArea = container.querySelector(".article-grid-area");
    const pagination = container.querySelector(".pagination");
    let page = 0;

    async function showArticles() {
        // becomes e.g. typeId=1&tagIds=1&tagIds=3&page=0
        const query = new URLSearchParams(new FormData(form));
        query.set("page", page);

        try {
            const result = await getArticleGrid(campaignId, query);
            gridArea.innerHTML = result.html;
            pagination.innerHTML = createPagination(result.page, result.totalPages);
        } catch (err) {
            console.error(err);
            gridArea.innerHTML = "<p>Could not load articles.</p>";
            pagination.innerHTML = "";
        }
    }

    // A new filter always starts from the first page
    form.addEventListener("change", () => {
        page = 0;
        showArticles();
    });

    pagination.addEventListener("click", (event) => {
        const button = event.target.closest("button[data-page]");
        if (!button || button.disabled) {
            return;
        }
        page = Number(button.dataset.page);
        showArticles();
        container.scrollIntoView({behavior: "smooth"});
    });

    await showArticles();
}