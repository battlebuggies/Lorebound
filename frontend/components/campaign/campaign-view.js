import { apiGet } from "../../api.js";
import { getActionBarItems } from "../articles/campaign-page/action-bar.js";
import { showArticleSection } from "../articles/filter-form/article-section.js";
import { isLoggedIn } from "../login/login-form.js";

export async function getCampaign(params) {
    const campaignId = params.get("campaignId");

    const campaign = await apiGet(`campaign/${campaignId}`);
    const loggedIn = await isLoggedIn();

    document.getElementById("content").innerHTML = `
        <div class="campaign-top-bar">
            <a class="campaign-back" href="#">← Back to campaigns</a>
            ${loggedIn ? `
                <a class="campaign-edit-btn" href="#/campaign/${campaignId}/edit">Edit Campaign</a>
            ` : ""}
        </div>

        <img src="${campaign.bannerPath || ""}"
             alt="${campaign.title}"
             class="campaign-detail-banner">

        <p>${campaign.description || "No description available."}</p>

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