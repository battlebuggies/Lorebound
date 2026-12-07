
export function getCreateCampaignForm() {
    return `
        <h1>Create Campaign</h1>

        <form id="create-campaign-form">
            <label>
                Title
                <input type="text" name="title" required>
            </label>

            <label>
                Description
                <textarea name="description"></textarea>
            </label>

            <label>
                Banner URL
                <input type="text" name="bannerPath">
            </label>

            <button type="submit">Create Campaign</button>
        </form>
    `;
}

export function getEditCampaignForm(campaign) {
    return `
        <h1>Edit Campaign</h1>

        <form id="edit-campaign-form">
            <label>
                Title
                <input
                    type="text"
                    name="title"
                    value="${campaign.title || ""}"
                    required
                >
            </label>

            <label>
                Description
                <textarea name="description">${campaign.description || ""}</textarea>
            </label>

            <label>
                Banner URL
                <input
                    type="text"
                    name="bannerPath"
                    value="${campaign.bannerPath || ""}"
                >
            </label>

            <button type="submit">Save Changes</button>
        </form>

        <button id="delete-campaign-button" type="button">
            Delete Campaign
        </button>
    `;
}
