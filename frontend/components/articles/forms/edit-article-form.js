const API_URL = "http://localhost:8080";

let articleId;

export function getEditArticle() {
    return `
    <form id="article-edit-form" class="article-edit-form">

        <h1 id="form-title">Edit Article</h1>

        <div class="form">
            <label for="title">Title:</label>
            <input type="text" id="title" required>
        </div>

        <div class="form">
            <label for="imgPath">Image URL:</label>
            <input type="url" id="imgPath">
        </div>

        <div class="form">
            <label for="tags">Tags:</label>
            <input type="text" id="tags">
            <small>Separate each tag with a comma.</small>
        </div>

        <div class="form">
            <label for="body">Article body:</label>
            <textarea id="body" rows="20"></textarea>
        </div>

        <div class="form">
            <div class="form-checkbox">
                <input type="checkbox" id="isPublished">
                <label for="isPublished">Published</label>
            </div>
        </div>
        
        <div id="article-fields"></div>

        <div class="form">
            <input type="submit" value="Save changes">
        </div>

    </form>
    <button class="button" id="article-edit-form-delete-btn">Delete Article</button>
`
        ;
}

async function deleteArticle() {
    let path = window.location.hash;
    articleId = path
        .substring("#/editArticle".length)
        .replace("/", "");

    if (!articleId) {
        alert("No article ID provided.");
        return;
    }



    try {
        const response = await fetch(
            `${API_URL}/delete/article/${articleId}`,
            {
                method: "DELETE",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(articleId)
            }
        );

        if (!response.ok) {
            throw new Error("Could not delete article");
        }

        alert("Article with id: " + articleId + " deleted successfully!");

        // Return the user to the landing page
        //TODO: Decide where to place the user.
        // Initial thought was to go back to the campaign
        window.location.hash = `#/`;



    } catch (error) {
        console.error(error);
        alert("Failed to delete article.");
    }

}

export async function setupEditArticle() {
    let path = window.location.hash;

    articleId = path
        .substring("#/editArticle".length)
        .replace("/", "");

    if (!articleId) {
        alert("No article ID provided.");
        return;
    }

    document.getElementById("article-edit-form")
        .addEventListener("submit", saveArticle);
    document.getElementById("article-edit-form-delete-btn")
        .addEventListener("click", deleteArticle)

    await loadArticle();
}

async function loadArticle() {
    try {
        const response = await fetch(
            `${API_URL}/article/${articleId}`
        );

        if (!response.ok) {
            throw new Error("Could not load article");
        }

        const article = await response.json();

        console.log("Received article:", article);

        document.getElementById("title").value = article.title;

        document.getElementById("imgPath").value = article.imgPath ?? "";

        document.getElementById("body").value = article.body ?? "";

        document.getElementById("tags").value = (article.tags ?? []).join(", ");

        document.getElementById("isPublished").checked = article.isPublished;

        document.getElementById("form-title").textContent = `Edit ${article.type}`;

        renderArticleFields(article.fields ?? []);

    } catch (error) {
        console.error(error);
        alert("Failed to load article.");
    }
}

async function saveArticle(event) {
    event.preventDefault();

    const article = {
        title: document.getElementById("title").value,
        body: document.getElementById("body").value,
        imgPath: document.getElementById("imgPath").value,
        isPublished: document.getElementById("isPublished").checked,

        tags: document.getElementById("tags").value
            .split(",")
            .map(tag => tag.trim())
            .filter(tag => tag !== ""),
        fields: Array.from(
            document.querySelectorAll(".article-field")
        ).map(input => ({
            templateFieldId: Number(input.dataset.templateFieldId),
            value: input.value
        }))
    };

    try {
        const response = await fetch(
            `${API_URL}/article/${articleId}`,
            {
                method: "PUT",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(article)
            }
        );

        if (!response.ok) {
            throw new Error("Could not update article");
        }

        alert("Article updated successfully!");

    } catch (error) {
        console.error(error);
        alert("Failed to update article.");
    }
}

function renderArticleFields(fields) {

    const container = document.getElementById("article-fields");

    container.replaceChildren();

    fields.forEach((field, index) => {

        const div = document.createElement("div");
        div.className = "form";

        const label = document.createElement("label");
        label.htmlFor = `field-${index}`;
        label.textContent = field.title;

        const input = document.createElement("input");
        input.type = "text";
        input.id = `field-${index}`;
        input.className = "article-field";
        input.value = field.value ?? "";

        input.dataset.templateFieldId =
            field.templateFieldId;

        div.append(label, input);
        container.appendChild(div);
    });
}