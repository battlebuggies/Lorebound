
export function createPagination(page, totalPages) {
    if (totalPages <= 1) {
        return "";
    }

    return `
        <button type="button" data-page="${page - 1}" aria-label="Previous page" ${page === 0 ? "disabled" : ""}>‹</button>
        <span>Page ${page + 1} of ${totalPages}</span>
        <button type="button" data-page="${page + 1}" aria-label="Next page" ${page + 1 >= totalPages ? "disabled" : ""}>›</button>
    `;
}