import {apiGet, apiPut, apiDelete} from "../../../api.js";


function getEditCampaignForm(campaignId) {
    return `
        <div class="lb-form-page">

            <form id="edit-campaign-form" class="lb-form">

                <h1>Edit Campaign</h1>

                <div class="lb-form-group">
                    <label for="campaign-title">Title</label>
                    <input
                        required
                        type="text"
                        id="campaign-title">
                </div>

                <div class="lb-form-group">
                    <label for="campaign-description">Description</label>
                    <textarea
                        required
                        id="campaign-description"
                        rows="6"></textarea>
                </div>

                <div class="lb-form-group">
                    <label for="campaign-banner-url">Banner URL</label>
                    <input
                        type="url"
                        id="campaign-banner-url">
                </div>

                <div class="lb-form-actions">
                    <button type="submit">
                        Save Changes
                    </button>

                    <a href="#/campaign/${campaignId}">
                        Cancel
                    </a>

                    <button
                        type="button"
                        id="delete-campaign-btn">
                        Delete Campaign
                    </button>
                </div>

            </form>

        </div>
    `;
}

export async function renderEditCampaign(params) {
    const campaignId = params.get("campaignId");

    const campaign = await apiGet(`campaign/${campaignId}`);

    document.getElementById("content").innerHTML = getEditCampaignForm(campaignId, campaign);

    document.getElementById("campaign-title").value =
        campaign.title ?? "";

    document.getElementById("campaign-description").value =
        campaign.description ?? "";

    document.getElementById("campaign-banner-url").value =
        campaign.bannerPath ?? "";

    const form = document.getElementById("edit-campaign-form");

    form.addEventListener("submit", async (event) => {

        event.preventDefault();

        const campaign = {
            title:
            document.getElementById(
                "campaign-title"
            ).value,

            description:
            document.getElementById(
                "campaign-description"
            ).value,

            bannerPath:
            document.getElementById(
                "campaign-banner-url"
            ).value
        };

        await apiPut(`campaign/${campaignId}`,campaign);

        window.location.hash =
            `#/campaign/${campaignId}`;
    });

    setupDeleteCampaignButton(campaignId);
}

function setupDeleteCampaignButton(campaignId) {
    const deleteButton = document.getElementById("delete-campaign-btn");

    if (!deleteButton) return;

    deleteButton.addEventListener("click", async () => {
        const confirmed = confirm("Are you sure you want to delete this campaign?");

        if (!confirmed) return;

        try {
            await apiDelete(`campaign/delete/${campaignId}`);

            window.location.hash = `#`;
        } catch (error) {
            console.error("Delete failed:", error);
            alert("Could not delete campaign: " + error.message);
        }
    });
}