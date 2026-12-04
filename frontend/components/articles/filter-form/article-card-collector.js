import {createGridArticle} from "./article-card.js";
import {apiGet} from "../../../api.js";

export async function getArticlePage(){

    const articles = await apiGet("article/1")

      document.getElementById("content").innerHTML
    = `
    <h1>Article</h1>
    
    ${createGridArticle(articles)}
    
    `


}