import {apiGet} from "../../../api.js";
import {isLoggedIn} from "../../login/login-form.js";

export async function getArticle(params) {
    const campaignId = params.get("campaignId")
    const articleId = params.get("articleId")
    const loggedIn = await isLoggedIn();

    if (!articleId) {
        alert("No article ID provided.");
        return;
    }

    let article = await apiGet(`articleLinks/${articleId}`);
    document.getElementById("content").innerHTML = `
        <div class="article-view">

            <div class="article-top-bar">
                <a class="article-back" href="#/campaign/${campaignId}">← Back to campaign</a>
                <a class="article-edit-btn" href="#/campaign/${campaignId}/article/${articleId}/edit">Edit article</a>
            </div>

            <header class="article-header">
                <h1>${article.title}</h1>
                <span class="article-type">${article.type}</span>
            </header>

            <div class="article-layout">
                ${createPanel(article)}

                <section class="article-body">${article.body || "No text yet."}</section>
            </div>

        </div>
    `;
}

// The side panel: picture, field values and tags.
// Parts the article does not have are left out, and so is the whole panel if nothing is left.
function createPanel(article) {
    const hasFacts = article.fields.length > 0 || article.tags.length > 0;

    if (!article.imgPath && !hasFacts) {
        return "";
    }

           ${article.fields.map(field => `
                <p>${field.title}: ${field.value}</p>
            `).join("")}

            <h3>Tags</h3>

            ${article.tags.map(tag => `
                <span class="article-tag">${tag}</span>
            `).join("")}
        </div>
        
         ${loggedIn ? `
        <a href="#/campaign/${campaignId}/article/${articleId}/edit">Edit Article</a>
    ` :  ""}
`
    return `
        <aside class="article-panel">
            ${article.imgPath
        ? `<img class="article-picture" src="${article.imgPath}" alt="${article.title}">`
        : ""}

            ${hasFacts ? `
                <dl class="article-facts">
                    ${article.fields.map(field => `
                        <div class="article-fact">
                            <dt>${field.title}</dt>
                            <dd>${field.value}</dd>
                        </div>
                    `).join("")}

                    ${article.tags.length ? `
                        <div class="article-fact article-fact-tags">
                            <dt>Tags</dt>
                            <dd>
                                ${article.tags.map(tag => `<span class="article-tag">${tag}</span>`).join("")}
                            </dd>
                        </div>
                    ` : ""}
                </dl>
            ` : ""}
        </aside>
    `;
}