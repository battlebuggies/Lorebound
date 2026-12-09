export function createFilterForm({types, tags}) {
    return `
        <form id="filter-form">
            <label>Type
                <select name="typeId">
                    <option value="">All types</option>
                    ${types.map(type => `<option value="${type.id}">${type.title}</option>`).join('')}
                </select>
            </label>

            <fieldset>
                <legend>Tags</legend>
                ${tags.map(tag => `
                    <label><input type="checkbox" name="tagIds" value="${tag.id}"> ${tag.title}</label>
                `).join('')}
            </fieldset>
        </form>
    `;
}