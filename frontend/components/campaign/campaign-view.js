
import { apiGet, getSessionLogs } from "../../api.js";
import { getActionBarItems } from "../articles/campaign-page/action-bar.js";
import { showArticleSection } from "../articles/filter-form/article-section.js";
import { isLoggedIn } from "../login/login-form.js";

export async function getCampaign(params) {
    const campaignId = params.get("campaignId");

    const campaign = await apiGet(`campaign/${campaignId}`);
    const loggedIn = await isLoggedIn();

    document.getElementById("content").innerHTML = `
        <a href="#">← Back to campaigns</a>

        <img src="${campaign.bannerPath || ""}"
             alt="${campaign.title}"
             class="campaign-detail-banner">

        <p>${campaign.description || "No description available."}</p>

        ${loggedIn ? `
            <a href="#/campaign/${campaignId}/edit">Edit Campaign</a>
        ` : ""}

        <section id="campaign-articles"></section>

        <hr>

        <section id="campaign-session-logs">
            <h2>Session Logs</h2>

            ${loggedIn ? `
                <a href="#/log?campaign_id=${campaignId}">
                    + Create Session Log
                </a>
            ` : ""}

            <div id="session-logs"></div>
        </section>
    `;

    if (loggedIn) {
        getActionBarItems(campaignId);
    }

    await Promise.all([
        showArticleSection(
            campaignId,
            document.getElementById("campaign-articles")
        ),
        renderSessionLogs(campaignId)
    ]);
}

export async function renderSessionLogs(campaignId) {
    const container = document.getElementById("session-logs");

    if (!container) return;

    container.textContent = "Loading session logs...";

    try {
        const logs = await getSessionLogs(campaignId);

        if (!container.isConnected) return;

        if (logs.length === 0) {
            container.textContent = "No session logs yet.";
            return;
        }

        container.innerHTML = "";

        logs.forEach(log => {
            const article = document.createElement("article");
            article.className = "session-log";

            const title = document.createElement("h3");
            title.textContent = log.title;

            const date = document.createElement("small");
            date.textContent = log.createdAt;

            const body = document.createElement("p");
            body.textContent = log.body;

            article.append(title, date, body);
            container.appendChild(article);
        });

    } catch (error) {
        console.error(error);

        if (container.isConnected) {
            container.textContent = "Could not load session logs.";
        }
    }
}
