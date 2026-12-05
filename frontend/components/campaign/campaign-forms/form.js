

export function getCreateCampaignForm() {
    return `
        <h1>Create campaign</h1>

        <form id="create-campaign-form" class="form">
            <label>
                Title:
                <input required type="text" id="campaign-title">
            </label>

            <label>
                Description:
                <input required type="text" id="campaign-description">
            </label>

            <label>
                Banner URL:
                <input type="url" id="campaign-banner-url">
            </label>

            <button type="submit">Create</button>
            <a href="#/campaign">Back</a>
        </form>
    `;
}


export function getEditCampaignForm(campaign) {
    return `
        <h1>Edit campaign</h1>

        <form id="edit-campaign-form" class="form">
            <label>
                Title:
                <input required type="text" id="campaign-title"
                       value="${campaign.title ?? ""}">
            </label>

            <label>
                Description:
                <input required type="text" id="campaign-description"
                       value="${campaign.description ?? ""}">
            </label>

            <label>
                Banner URL:
                <input type="url" id="campaign-banner-url"
                       value="${campaign.bannerPath ?? ""}">
            </label>

            <button type="submit">Save changes</button>
            <a href="#/campaign">Back</a>
            <button type="button" id="delete-campaign-btn">Delete Campaign</button>
        </form>
    `;
}

export function readCampaignForm() {
    return {
        title: document.getElementById("campaign-title").value.trim(),
        description: document.getElementById("campaign-description").value.trim(),
        bannerPath: document.getElementById("campaign-banner-url").value.trim()
    };
}
