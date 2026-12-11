import { apiGet } from "../../api.js";
import { getActionBarItems } from "../articles/campaign-page/action-bar.js";
import { showArticleSection } from "../articles/filter-form/article-section.js";
import { isLoggedIn } from "../login/login-form.js";

export async function getCampaign(params) {
    const campaignId = params.get("campaignId");

    const campaign = await apiGet(`campaign/${campaignId}`);
    const loggedIn = await isLoggedIn();

    document.getElementById("content").innerHTML = `
        <a href="#">← Back to campaigns</a>

        <h1>${campaign.title}</h1>

        <img src="${campaign.bannerPath || ""}"
             alt="${campaign.title}"
             class="campaign-detail-banner">

        <p>${campaign.description || "No description available."}</p>

        ${loggedIn ? `
            <a href="#/campaign/${campaignId}/edit">Edit Campaign</a>
        ` : ""}

        <section id="campaign-articles"></section>
    `;

    if (loggedIn) {
        getActionBarItems(campaignId);
    }

    await showArticleSection(
        campaignId,
        document.getElementById("campaign-articles")
    );
}