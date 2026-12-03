export function getArticleCardHTML(article){

    return `
    <a href="#/article?id=${article.id}" class="article-card">
        <img src="${article.imgPath}" alt="No Image"
        
        <div class="article-card-content">
        
        <h3>${article.title}</h3>
        
            <span class="article-type">
            ${article.type}
            </span>
        
            <div class="tags">
                ${article.tags.map(tag =>
                `<span>${tag.name}</span>`)
                .join('')}
             </div>
                
      </div>          
    
    </a>
        
    `
}