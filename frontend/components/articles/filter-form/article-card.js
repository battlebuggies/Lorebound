function createArticleCard(article){

    return `
    <a href="#/viewArticle/${article.id}" class="article-card">
        <img src="${article.imgPath}" alt="No Image">
        
        <div class="article-card-content">
        
        <h3>${article.title}</h3>
        
            <span class="article-type">
            ${article.articleType}
            </span>
        
            <div class="tags">
                ${article.tags.map(tag =>
                `<span>${tag.title}</span>`)
                .join('')}
             </div>     
      </div>          
    
    </a>
        `
}

export function createGridArticle(articles) {
    return ` 
        <div class="article-grid">
            ${articles.map(article =>
        createArticleCard(article))
        .join('')}
        </div>
    `
}