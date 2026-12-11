function createArticleCard(article, campaignId){

    return `
    <a href="#/campaign/${campaignId}/article/${article.id}" class="article-card">
        <img src="${article.imgPath}" alt="">
        
        <div class="article-card-content">
        
        <h3>${article.title}</h3>
        
            <span class="article-type">
            ${article.articleType}
            </span>
        
            <div class="tags">
                ${article.tags.map(tag =>
        `<span>${tag}</span>`)
        .join('')}
             </div>     
      </div>          
    
    </a>
        `
}

export function createGridArticle(articles, campaignId) {
    return ` 
        <div class="article-grid">
            ${articles.map(article =>
        createArticleCard(article, campaignId))
        .join('')}
        </div>
    `
}