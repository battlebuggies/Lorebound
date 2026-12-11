import {apiPost} from "../../../api.js";


function getCreateCampaignForm() {
    return `
        <h1>Create Campaign</h1>

        <form id="create-campaign-form" class="form">

            <label>
                Title:
                <input
                    required
                    type="text"
                    id="campaign-title">
            </label>

            <label>
                Description:
                <input
                    required
                    type="text"
                    id="campaign-description">
            </label>

            <label>
                Banner URL:
                <input
                    type="url"
                    id="campaign-banner-url">
            </label>

            <button type="submit">
                Create
            </button>

            <a href="#/">Back</a>

        </form>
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