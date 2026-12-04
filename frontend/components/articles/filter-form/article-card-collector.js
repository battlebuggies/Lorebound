import {createGridArticle} from "./article-card";
import {apiGet} from "../../../api";

export async function getArticlePage(){

    const articles = await apiGet()

        return `
    <h1>Article</h1>
    
    ${createGridArticle(articles)}
    
    `
}