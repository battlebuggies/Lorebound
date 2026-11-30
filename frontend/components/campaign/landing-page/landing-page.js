
function renderCampaignLandingPage(campaigns) {
    const app = document.getElementById("app");

    app.innerHTML = `
        <h1>Campaigns</h1>
        <div class="campaign-grid">
            ${campaigns.map(campaign => `
                <div class="campaign-card"
                     onclick="openCampaign(${Number(campaign.id)})">

                    <div class="campaign-banner"
                         style="background-image: url('${campaign.bannerPath || ""}')">

                        <h2>${campaign.title}</h2>

                    </div>
                </div>
            `).join("")}
        </div>
    `;
}

function renderCampaignDetails(campaign) {
    const app = document.getElementById("app");

    app.innerHTML = `
        <button onclick="showCampaigns()">← Back to campaigns</button>

        <h1>${campaign.title}</h1>

        <img
            src="${campaign.bannerPath || ""}"
            alt="${campaign.title}"
            class="campaign-detail-banner"
        >

        <p>${campaign.description || "No description available."}</p>
    `;

}

renderCampaignLandingPage();