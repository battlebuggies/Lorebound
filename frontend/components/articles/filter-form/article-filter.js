// Only gets the types and tags that exist on this campaign's articles
export function createFilterForm({types, tags}) {
    return `
        <form id="filter-form" class="filter-panel">
            <h3>Filter articles</h3>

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
        </form>
    `;
}