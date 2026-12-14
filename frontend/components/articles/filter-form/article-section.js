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
            ${await createFilterForm(options)}
        </div>
    `;

    if (hasNoArticles) {
        return;
    }

    const form = container.querySelector("#filter-form");
    const gridArea = container.querySelector(".article-grid-area");
    const pagination = container.querySelector(".pagination");
    let page = 0;
    let latestRequest = 0; // lets us ignore responses that arrive after a newer request was sent


    // I found this a bit complicated so I've asked claude to write down some comments for it.
    async function showArticles() {
        // Give this request a number. Each new request gets a higher number,
        // so latestRequest always holds the number of the newest request.
        const requestId = ++latestRequest;

        // becomes e.g. typeId=1&tagIds=1&tagIds=3&page=0
        const query = new URLSearchParams(new FormData(form));
        query.set("page", page);

        try {
            // try = "attempt this". We ask the backend for the cards and wait for the answer.
            // If anything in here goes wrong, JavaScript skips the rest of the try block
            // and jumps straight down to catch.
            const result = await getArticleGrid(campaignId, query);

            // While we were waiting, the user may have clicked another filter or page.
            // Then this answer is outdated, so we drop it and keep the newer one.
            if (requestId !== latestRequest) {
                return;
            }

            gridArea.innerHTML = result.html;
            pagination.innerHTML = createPagination(result.page, result.totalPages);
        } catch (err) {
            // catch = "this is what we do if the attempt failed".
            // It runs when the backend is down, the network fails, or the backend
            // answers with an error (apiGet throws an Error when the response is not ok).

            // An outdated request can fail too, and it must not wipe out the newer cards.
            if (requestId !== latestRequest) {
                return;
            }

            console.error(err); // the technical details, for you in the Console (F12)
            gridArea.innerHTML = "<p>Could not load articles.</p>"; // the message the user sees
            pagination.innerHTML = ""; // remove old page buttons, since there are no pages to show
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