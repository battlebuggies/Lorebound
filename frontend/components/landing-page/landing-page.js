import {getCampaignFormHTML, readCampaignForm, fillCampaignForm} from "../campaign/campaign-forms/form.js";
import {deleteCampaign, showCampaigns} from "../campaign/campaign.js";
import {getActionBarItems} from "../articles/campaign-page/action-bar.js";

export function getLandingPage() {
    return "<h1>Landing Page</h1>";
}

export function renderCampaignLandingPage(campaigns, openCampaign, createCampaign) {
    console.log(campaigns);
    console.log("in the render campaign function")
    const app = document.getElementById("content");

    app.innerHTML = `
        <h1>Campaigns</h1>

        <button id="add-campaign-btn">+ Create Campaign</button>

        <div class="campaign-grid">
            ${campaigns.map(campaign => `
                <div class="campaign-card" data-id="${campaign.id}">
                    <div class="campaign-banner-img"
                         style="background-image: url('${campaign.bannerPath || ""}')">
                        <h2>${campaign.title}</h2>
                    </div>
                </div>
            `).join("")}
        </div>
    `;

    document.getElementById("add-campaign-btn")
        .addEventListener("click", createCampaign);

    document.querySelectorAll(".campaign-card").forEach(card => {
        card.addEventListener("click", () => {
            openCampaign(Number(card.dataset.id));
        });
    });
}

export function renderCampaignDetails(campaign, backBtn, editCampaign) {
    const app = document.getElementById("content");

    app.innerHTML = `
        <button id="back-btn">← Back to campaigns</button>

        <h1>${campaign.title}</h1>

        <img src="${campaign.bannerPath || ""}"
             alt="${campaign.title}"
             class="campaign-detail-banner">
        <p>${campaign.description || "No description available."}</p>
                <p><a href="#/articles?campaignId=${campaign.id}">View articles</a></p>
        
       <div class="action-bar-container">
</div>
        <button id="edit-campaign-btn">Edit Campaign</button>        
        
    `;
    getActionBarItems();

    document.getElementById("back-btn")
        .addEventListener("click", backBtn);

    document.getElementById("edit-campaign-btn")
        .addEventListener("click", () => {
            editCampaign(campaign.id);

        });



}
export function renderCreateCampaignForm(
    backBtn,
    createCampaign,
    mode = "create",
    editCampaign = null,
    existingCampaign = null,
    deleteCampaign = null
) {

    const content = document.getElementById("content");

    // First, insert the form into the page, fills the data with existing data if it is an edit
    content.innerHTML = getCampaignFormHTML(mode);
    if (mode === "edit" && existingCampaign) {
        fillCampaignForm(existingCampaign);

        // After delete, reloads showCampaigns
        document.getElementById("delete-campaign-btn")
            .addEventListener("click", () => {
                deleteCampaign(existingCampaign.id).then(() => showCampaigns())
                    .catch(error => console.error("Delete failed:", error));
            });
    }

    // Now the buttons and form exist
    document.getElementById("back-btn")
        .addEventListener("click", backBtn);

    document.getElementById("campaign-form")
        .addEventListener("submit", async (event) => {
            event.preventDefault();

            try {
                const campaign = readCampaignForm();

                if (mode === "edit") {
                    await editCampaign(campaign, existingCampaign.id);
                } else {
                    await createCampaign(campaign);
                }

            } catch (error) {
                console.error("Save failed:", error);
                alert("Could not save campaign: " + error.message);
            }
        });
}