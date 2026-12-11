import {apiGet, apiPut, apiDelete} from "../../../api.js";


function getEditCampaignForm(campaignId) {
    return `
       $isLoggedin ? <h1>Edit campaign</h1>

        <form id="edit-campaign-form" class="form">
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

            <button type="submit">Save changes</button>
            <a href="#/campaign/${campaignId}">Back</a>
            <button type="button" id="delete-campaign-btn">Delete Campaign</button>
        </form>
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