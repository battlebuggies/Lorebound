const BASE_URL = "http://localhost:8080/"
async function setupArticle() {
    // TODO: Connect to backend
    let res = await fetch(BASE_URL + "article/35");

    if (!res.ok) {
        throw new Error(`Failed to fetch article: ${res.status}`);
    }

    return await res.json();
}

export async function getArticle() {
    let article = await setupArticle();
    console.log(article);
    let user_has_role_admin = true;
    return `
        <div class="article-view">
            <h1>${article.title}</h1>
            <button onclick="deleteArticle(article.id)"></button>

            <img src="${article.imgPath}" 
                 alt="${article.title}">

            <p>Type: ${article.type}</p>

            <p>Status: ${article.isPublished ? "Published" : "Draft"}</p>
             
            <h3>Article Body:</h3>
            <p>${article.body}</p>

            <h3>Fields</h3>

           ${article.fields.map(field => `
                <p>${field.title}: ${field.value}</p>
            `).join("")}

            <h3>Tags</h3>

            ${article.tags.map(tag => `
                <span class="article-tag">${tag}</span>
            `).join("")}
        </div>
    `;
}