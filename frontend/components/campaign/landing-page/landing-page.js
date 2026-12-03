import {getCampaignFormHTML, readCampaignForm, fillCampaignForm} from "../campaign-forms/form.js";
import {deleteCampaign} from "../campaign.js";

export function getLandingPage() {
    return "<h1>Landing Page</h1>";
}

export function renderCampaignLandingPage(campaigns, onOpenCampaign, onCreateCampaign) {
    console.log(campaigns);
    console.log("in the render campaign function")
    const app = document.getElementById("content");

    app.innerHTML = `
        <h1>Campaigns</h1>

        <button id="add-campaign-btn">+ Create Campaign</button>

        <div class="campaign-grid">
            ${campaigns.map(campaign => `
                <div class="campaign-card" data-id="${campaign.id}">
                    <div class="campaign-banner"
                         style="background-image: url('${campaign.bannerPath || ""}')">
                        <h2>${campaign.title}</h2>
                    </div>
                </div>
            `).join("")}
        </div>
    `;

    document.getElementById("add-campaign-btn")
        .addEventListener("click", onCreateCampaign);

    document.querySelectorAll(".campaign-card").forEach(card => {
        card.addEventListener("click", () => {
            onOpenCampaign(Number(card.dataset.id));
        });
    });
}

export function renderCampaignDetails(campaign, onBack, onEdit, onDelete) {
    const app = document.getElementById("content");

    app.innerHTML = `
        <button id="back-btn">← Back to campaigns</button>

        <h1>${campaign.title}</h1>

        <img src="${campaign.bannerPath || ""}"
             alt="${campaign.title}"
             class="campaign-detail-banner">

        <p>${campaign.description || "No description available."}</p>
        
        <button id="edit-campaign-btn">Edit Campaign</button>        
        
    `;
    document.getElementById("back-btn")
        .addEventListener("click", onBack);

    document.getElementById("edit-campaign-btn")
        .addEventListener("click", () => {
            onEdit(campaign.id);

        });



}
export function renderCreateCampaignForm(
    onBack,
    onCreate,
    mode = "create",
    onUpdate = null,
    existingCampaign = null,
    ) {

    const content = document.getElementById("content");

    // First, insert the form into the page, fills the data with existing data if its an edit
    content.innerHTML = getCampaignFormHTML(mode);
    if (mode === "edit" && existingCampaign) {
        fillCampaignForm(existingCampaign);
        document.getElementById("delete-campaign-btn")
            .addEventListener("click", () => {
                deleteCampaign(existingCampaign.id);
            });

    }

    // Now the buttons and form exist
    document.getElementById("back-btn")
        .addEventListener("click", onBack);

    document.getElementById("campaign-form")
        .addEventListener("submit", async (event) => {
            event.preventDefault();

            try {
                const campaign = readCampaignForm();

                if (mode === "edit") {
                    await onUpdate(campaign, existingCampaign.id);
                } else {
                    await onCreate(campaign);
                }

            } catch (error) {
                console.error("Save failed:", error);
                alert("Could not save campaign: " + error.message);
            }
        });
}