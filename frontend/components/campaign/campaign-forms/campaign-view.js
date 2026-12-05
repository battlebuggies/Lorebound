

const BASE_URL = "http://localhost:8080";

//Connection with Backend to get all campaign, using the endpoint: getAllCampaigns
export async function loadAllCampaigns() {
    try {
        const response = await fetch(`${BASE_URL}/campaign`);

        if (!response.ok) {
            throw new Error("Could not fetch campaigns");
        }
        return await response.json();

    } catch (error) {
        console.error("Campaign loading error:", error);
        throw error;
    }

}
// Lists all campaigns, and displays every campaign with html
export async function getAllCampaigns() {
    const campaigns = await loadAllCampaigns();

    return `
        <h1>Campaigns</h1>

        <a href="#/createCampaign">+ Create Campaign</a>

        <div class="campaign-grid">
            ${campaigns.map(campaign => `
                <div class="campaign-card">
                    <a href="#/campaign/${campaign.id}">
                        <div class="campaign-banner-img"
                             style="background-image: url('${campaign.bannerPath || ""}')">
                            <h2>${campaign.title}</h2>
                        </div>
                    </a>
                </div>
            `).join("")}
        </div>
    `;
}

// Function to click on a campaign and get details
export async function getCampaign(id) {

//Connection with Backend, uses controller endpoint: getCampaignById
    const response = await fetch(`${BASE_URL}/campaign/${id}`);

    if (!response.ok) {
        throw new Error("Could not fetch campaign");
    }

    const campaign = await response.json();

    console.log("Campaign received:", campaign);
//Displays the selected campaign with html
    return `
        <a href="#/campaign">← Back to campaigns</a>
        <h1>${campaign.title}</h1>

        <img src="${campaign.bannerPath || ""}"
             alt="${campaign.title}"
             class="campaign-detail-banner">

        <p>${campaign.description || "No description available."}</p>

        <a href="#/editCampaign/${campaign.id}">Edit Campaign</a>
    `;
}