
import { getCampaignFormHTML } from "../campaign-forms/form.js";

export function renderCampaignLandingPage(campaigns, onOpenCampaign, onCreateCampaign) {
    const app = document.getElementById("app");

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

export function renderCampaignDetails(campaign, onBack) {
    const app = document.getElementById("app");

    app.innerHTML = `
        <button id="back-btn">← Back to campaigns</button>

        <h1>${campaign.title}</h1>

        <img src="${campaign.bannerPath || ""}"
             alt="${campaign.title}"
             class="campaign-detail-banner">

        <p>${campaign.description || "No description available."}</p>
    `;

    document.getElementById("back-btn")
        .addEventListener("click", onBack);
}

export function renderCreateCampaignForm(onBack) {
    const app = document.getElementById("app");

    app.innerHTML = getCampaignFormHTML("create");

    document.getElementById("back-btn")
        .addEventListener("click", onBack);
}