// Only gets the types and tags that exist on this campaign's articles
import {isLoggedIn} from "../../login/login-form.js";

export async function createFilterForm({types, tags}) {
    const hasArticles = types.length > 0 || tags.length > 0;

    return `
        <form id="filter-form" class="filter-panel">
            <h3>Filter articles</h3>
            
             ${!types.length && !tags.length
        ? `<p class="filter-empty">Filters appear when articles are added.</p>`
        : ''}

            ${types.length ? `
                <label>Type
                    <select name="typeId">
                        <option value="">All types</option>
                        ${types.map(type => `<option value="${type.id}">${type.title}</option>`).join('')}
                    </select>
                </label>
            ` : ''}

            ${tags.length ? `
                <fieldset>
                    <legend>Tags</legend>
                    ${tags.map(tag => `
                        <label><input type="checkbox" name="tagIds" value="${tag.id}"> ${tag.title}</label>
                    `).join('')}
                </fieldset>
            ` : ''}
            
              ${hasArticles && await isLoggedIn() ? `
                <label><input type="checkbox" name="drafts" value="true"> Drafts only</label>
            ` : ''}
        </form>
    `;
}