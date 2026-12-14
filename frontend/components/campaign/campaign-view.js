
import {apiDelete, apiGet} from "../../api.js";
import { getActionBarItems } from "../articles/campaign-page/action-bar.js";
import { showArticleSection } from "../articles/filter-form/article-section.js";
import { isLoggedIn } from "../login/login-form.js";

import {
    getSessionLogFormHTML,
    setupSessionLogForm
} from "../logs/create-log-form.js";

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

        ${loggedIn ? `
            <a href="#/campaign/${campaignId}/edit">
                Edit Campaign
            </a>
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
        renderSessionLogs(campaignId, loggedIn)
    ]);
}

export async function renderSessionLogs(
    campaignId,
    loggedIn = false
) {
    const container = document.getElementById("session-logs");

    if (!container) return;

    container.textContent = "Loading session logs...";

    try {
        const logs = await apiGet(`logs/${campaignId}`);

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

            if (loggedIn) {
                const editBtn = document.createElement("button");
                editBtn.textContent = "Edit Session Log";

                editBtn.addEventListener("click", () => {
                    container.innerHTML = getSessionLogFormHTML(
                        campaignId,
                        "edit"
                    );

                    setupSessionLogForm("edit", log, async () => {
                        await renderSessionLogs(campaignId, loggedIn);
                    });

                    const cancelBtn = document.createElement("button");
                    cancelBtn.textContent = "Cancel";

                    cancelBtn.addEventListener("click", async () => {
                        await renderSessionLogs(campaignId, loggedIn);
                    });

                    container.appendChild(cancelBtn);
                });

                const deleteBtn = document.createElement("button");
                deleteBtn.textContent = "Delete Session Log";

                deleteBtn.addEventListener("click", async () => {
                    if (!confirm(
                        "Are you sure you want to delete this session log?"
                    )) {
                        return;
                    }

                    try {
                        await apiDelete(`delete-log/${log.id}`);;

                        if (container.isConnected) {
                            await renderSessionLogs(campaignId, loggedIn);
                        }

                    } catch (error) {
                        console.error(error);
                        alert("Could not delete session log: " + error.message);
                    }
                });

                article.append(editBtn, deleteBtn);
            }

            container.appendChild(article);
        });

    } catch (error) {
        console.error(error);

        if (container.isConnected) {
            container.textContent = "Could not load session logs.";
        }
    }
}