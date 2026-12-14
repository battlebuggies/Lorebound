import {apiGet, apiPut, apiDelete} from "../../../api.js";

export function getEditArticle(campaignId) {
    return `
        <div class="lb-form-page">

            <form
                id="article-edit-form"
                class="lb-form">

                <h1 id="form-title">
                    Edit Article
                </h1>

                <div class="lb-form-group">
                    <label for="title">Title</label>
                    <input
                        type="text"
                        id="title"
                        required>
                </div>

                <div class="lb-form-group">
                    <label for="imgPath">
                        Image URL
                    </label>
                    <input
                        type="url"
                        id="imgPath">
                </div>

                <div class="lb-form-group">
                    <label for="tags">
                        Tags
                    </label>

                    <input
                        type="text"
                        id="tags">

                    <small>
                        Separate tags with commas.
                    </small>
                </div>

                <div class="lb-form-group">
                    <label for="body">
                        Article Body
                    </label>

                    <textarea
                        id="body"
                        rows="20"></textarea>
                </div>

                <div class="lb-form-group">

                    <div class="form-checkbox">

                        <input
                            type="checkbox"
                            id="isPublished">

                        <label for="isPublished">
                            Published
                        </label>

                    </div>

                </div>

                <div id="article-fields"></div>

                <div class="lb-form-actions">

                    <button type="submit">
                        Save Changes
                    </button>

                    <a
                        id="back-link"
                        href="#/campaign/${campaignId}">
                        Cancel
                    </a>

                    <button
                        type="button"
                        id="article-edit-form-delete-btn">
                        Delete Article
                    </button>

                </div>

            </form>

        </div>
    `;
}

export async function renderEditArticle(params) {

    const articleId = params.get("articleId");
    const campaignId = params.get("campaignId");

    const article = await apiGet(`article/${articleId}`);

    document.getElementById("content").innerHTML =
        getEditArticle(campaignId);

    fillForm(article);

    document.getElementById("back-link").href =
        `#/campaign/${campaignId}/article/${articleId}`;

    setupSaveArticle(
        articleId,
        campaignId
    );

    setupDeleteArticle(
        articleId,
        campaignId
    );

    renderArticleFields(
        article.fields ?? []
    );
}

function fillForm(article) {

    document.getElementById("title").value =
        article.title ?? "";

    document.getElementById("imgPath").value =
        article.imgPath ?? "";

    document.getElementById("body").value =
        article.body ?? "";

    document.getElementById("tags").value =
        (article.tags ?? []).join(", ");

    document.getElementById("isPublished").checked =
        article.isPublished;

    document.getElementById("form-title").textContent =
        `Edit ${article.type}`;
}

function setupSaveArticle(articleId, campaignId) {

    const form =
        document.getElementById(
            "article-edit-form"
        );

    form.addEventListener(
        "submit",
        async (event) => {

            event.preventDefault();

            const article = {
                title:
                document.getElementById(
                    "title"
                ).value,

                body:
                document.getElementById(
                    "body"
                ).value,

                imgPath:
                document.getElementById(
                    "imgPath"
                ).value,

                isPublished:
                document.getElementById(
                    "isPublished"
                ).checked,

                tags:
                    document
                        .getElementById("tags")
                        .value
                        .split(",")
                        .map(tag => tag.trim())
                        .filter(tag => tag),

                fields: Array.from(
                    document.querySelectorAll(
                        ".article-field"
                    )
                ).map(input => ({
                    templateFieldId: Number(
                        input.dataset.templateFieldId
                    ),
                    value: input.value
                }))
            };

            try {

                await apiPut(
                    `article/${articleId}`,
                    article
                );

                window.location.hash =
                    `#/campaign/${campaignId}/article/${articleId}`;

            } catch (error) {

                console.error(error);

                alert(
                    "Failed to update article."
                );
            }
        }
    );
}

function setupDeleteArticle(
    articleId,
    campaignId
) {

    const button =
        document.getElementById(
            "article-edit-form-delete-btn"
        );

    button.addEventListener(
        "click",
        async () => {

            const confirmed =
                confirm(
                    "Are you sure you want to delete this article?"
                );

            if (!confirmed) {
                return;
            }

            try {

                await apiDelete(
                    `delete/article/${articleId}`
                );

                window.location.hash =
                    `#/campaign/${campaignId}`;

            } catch (error) {

                console.error(error);

                alert(
                    "Failed to delete article."
                );
            }
        }
    );
}

function renderArticleFields(fields) {

    const container =
        document.getElementById(
            "article-fields"
        );

    container.replaceChildren();

    fields.forEach(
        (field, index) => {

            const div =
                document.createElement(
                    "div"
                );

            div.className = "form";

            const label =
                document.createElement(
                    "label"
                );

            label.htmlFor =
                `field-${index}`;

            label.textContent =
                field.title;

            const input =
                document.createElement(
                    "input"
                );

            input.type = "text";
            input.id = `field-${index}`;
            input.className =
                "article-field";

            input.value =
                field.value ?? "";

            input.dataset.templateFieldId =
                field.templateFieldId;

            div.append(
                label,
                input
            );

            container.appendChild(div);
        }
    );
}