
export function getCampaignFormHTML(mode = "create") {
    const isEdit = mode === "edit";
    return `
        <h1 id="header">${isEdit ? "Edit campaign" : "Create campaign"}</h1>

        <form id="campaign-form" class="form">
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

            <button type="submit">
                ${isEdit ? "Save changes" : "Create"}
            </button>
            <button type="button" id="back-btn">Back</button>
            <!-- Show delete button only when editing -->
            ${isEdit ? '<button type="button" id="delete-campaign-btn">Delete Campaign</button>' : ''}
        </form>
    `;
}


export function fillCampaignForm(campaign = {}) {
    document.getElementById("campaign-title").value = campaign.title ?? "";
    document.getElementById("campaign-description").value = campaign.description ?? "";
    document.getElementById("campaign-banner-url").value = campaign.bannerPath ?? "";
}

export function readCampaignForm() {
    return {
        title: document.getElementById("campaign-title").value.trim(),
        description: document.getElementById("campaign-description").value.trim(),
        bannerPath: document.getElementById("campaign-banner-url").value.trim(),
    };
}