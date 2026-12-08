import {getCampaignFormHTML, readCampaignForm, fillCampaignForm} from "../campaign-forms/form.js";
import {deleteCampaign, showCampaigns} from "../campaign.js";
import {getSessionLogs, deleteSessionLog} from "../../../api.js";
import {getCreateSessionLogForm, setupSessionLogForm} from "../../logs/create-log-form.js";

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

        <button id="edit-campaign-btn">Edit Campaign</button>

        <hr>

        <h2>Session Logs</h2>

        <a href="#/log?campaign_id=${campaign.id}">
            + Create Session Log
        </a>

        <div id="session-logs"></div>
    `;

    document.getElementById("back-btn")
        .addEventListener("click", backBtn);

    document.getElementById("edit-campaign-btn")
        .addEventListener("click", () => {
            editCampaign(campaign.id);
        });

    // Load and display session logs for this campaign
    renderSessionLogs(campaign.id);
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

            // Create an edit button for this session log.
            const editBtn = document.createElement("button");
            editBtn.textContent = "Edit Session Log";

            editBtn.addEventListener("click", () => {
                container.innerHTML = getCreateSessionLogForm(
                    campaignId, "edit"
                );
                // I chose to have it render the edit in the same page instead of having a new view and router for it specifically
                // When its in cards maybe it will need changing, but I think it might still look good.
                setupSessionLogForm("edit", log, () => {
                    renderSessionLogs(campaignId);
                });
            });

            const deleteBtn = document.createElement("button");
            deleteBtn.textContent = "Delete Session Log";

            deleteBtn.addEventListener("click", async () => {
                //IDK if that looks good enough but just a fail-safe is needed
                if (!confirm("Are you sure you want to delete this session log?")) {
                    return;
                }

                try {
                    await deleteSessionLog(log.id);
                    await renderSessionLogs(campaignId);
                } catch (error) {
                    console.error(error);
                }
            });

            article.append(title, date, body, editBtn, deleteBtn);
            container.appendChild(article);
        });

    } catch (error) {
        console.error(error);
        container.textContent = "Could not load session logs.";
    }
}