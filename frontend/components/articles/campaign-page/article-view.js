import {apiGet} from "../../../api.js";

export async function getArticle(params) {
    const campaignId = params.get("campaignId")
    const articleId = params.get("articleId")

    if (!articleId) {
        alert("No article ID provided.");
        return;
    }

    let article = await apiGet(`article/${articleId}`);
    document.getElementById("content").innerHTML = `
        <div class="article-view">
            <h1>${article.title}</h1>

            <img src="${article.imgPath}" 
                 alt="${article.title}">

            <p>Type: ${article.type}</p>
             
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
            
            <a href="#/campaign/${campaignId}">Back</a>

            
        </div>
        
        <a href="#/campaign/${campaignId}/article/${articleId}/edit">Edit Article</a>
    `;
}