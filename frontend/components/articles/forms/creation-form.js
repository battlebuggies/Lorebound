import {apiGet, apiPost} from "../../../api.js";
let articleFields = [];

async function getCreateArticle(type, campaignId) {

    articleFields = await apiGet(
        `article-types/${encodeURIComponent(type)}/fields`
    );

    return `
    <div class="lb-form-page">

    <form class="lb-form article-creation-form">

        <h1>Create ${type}</h1>

        <div class="lb-form-group">
            <label for="title">Title</label>
            <input
                type="text"
                name="title"
                id="title"
                required>
        </div>

        <div class="lb-form-group">
            <label for="imgPath">Image URL</label>
            <input
                type="url"
                name="imgPath"
                id="imgPath">
        </div>

        <input
            type="hidden"
            name="type"
            id="type-input"
            value="${type}">

        <input
            type="hidden"
            name="campaignId"
            id="campaignId"
            value="${campaignId}">

        <div class="lb-form-group">
            <label for="body">Article Body</label>
            <textarea
                name="body"
                id="body"
                rows="10"
                required></textarea>
        </div>

        <div class="lb-form-group">
            <label for="tags">Tags</label>
            <input
                type="text"
                name="tags"
                id="tags"
                placeholder="Magic, Legendary, Weapon">

            <small>Separate tags with commas.</small>
        </div>

        <div class="lb-form-group">
            <div class="form-checkbox">

                <input
                    type="checkbox"
                    id="isPublished">

                <label for="isPublished">
                    Publish immediately
                </label>

            </div>
        </div>
${articleFields.map((field, index) => `
    <div class="lb-form-group">

        <label for="field-${index}">
            ${field.title}
        </label>

        <input
            type="hidden"
            name="fields[${index}].templateFieldId"
            value="${field.id}">

        <input
            type="text"
            id="field-${index}"
            name="fields[${index}].value">

    </div>
`).join("")}

          <div class="lb-form-actions">

            <button type="submit">
                Create Article
            </button>

            <a href="#/campaign/${campaignId}">
                Cancel
            </a>

        </div>

    </form>

    </div>
`;
}


export async function renderCreateArticleForm(params) {
    const campaignId = params.get("campaignId");
    const type = decodeURIComponent(params.get("articleType"));

    document.getElementById("content").innerHTML =
        await getCreateArticle(type, campaignId);

    const form = document.querySelector(".article-creation-form");

    if (!form) {
        return;
    }

    form.addEventListener("submit", async function (event) {
        event.preventDefault();

        const article = {
            title: document.getElementById("title").value,
            imgPath: document.getElementById("imgPath").value,
            type: document.getElementById("type-input").value,
            body: document.getElementById("body").value,
            tags: document.getElementById("tags").value,
            campaignId: Number(document.getElementById("campaignId").value),
            isPublished: document.getElementById("isPublished").checked,
            fields: articleFields.map((field, index) => ({
                templateFieldId: field.id,
                value: document.getElementById(`field-${index}`).value
            }))
        };

        try {
            const articleId = await apiPost(
                "create-article",
                article
            );

            window.location.hash = `#/campaign/${campaignId}/article/${encodeURIComponent(articleId)}`;

        } catch (error) {
            console.error(error);
            alert("Failed to create article.");
        }
    });

}
