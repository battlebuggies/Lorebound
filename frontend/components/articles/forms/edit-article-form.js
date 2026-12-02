console.log("Javascript loaded")
const API_URL = "http://localhost:8080"; //Shuold be changed in production

const params = new URLSearchParams(window.location.search);
const articleId = params.get("id");
console.log("Article ID:", articleId);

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
        document.getElementById("tags").value = article.tags.join(", ");
        document.getElementById("isPublished").checked = article.isPublished;

        document.getElementById("form-title").textContent =
            `Edit ${article.type}`;

    } catch (error) {
        console.error(error);
        alert("Failed to load article.");
    }
}

if (articleId) {
    loadArticle();
} else {
    alert("No article ID provided.");
}

document.getElementById("article-edit-form")
    .addEventListener("submit", saveArticle);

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
            .filter(tag => tag !== "")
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

