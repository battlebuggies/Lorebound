import {apiPost} from "../../../api.js";


function getCreateCampaignForm() {
    return `
        <div class="lb-form-page">

            <form id="create-campaign-form" class="lb-form">

                <h1>Create Campaign</h1>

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
                        Create Campaign
                    </button>

                    <a href="#/">
                        Cancel
                    </a>
                </div>

            </form>

        </div>
    `;
}

export async function renderCreateCampaign() {

    document.getElementById("content").innerHTML = getCreateCampaignForm();

    const form = document.getElementById("create-campaign-form");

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

        const createdCampaign = await apiPost("campaign",campaign);

        window.location.hash =
            `#/campaign/${createdCampaign.id}`;
    });
}