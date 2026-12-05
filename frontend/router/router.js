import * as Views from "../views/views.js";
import { HttpError } from "../errors/error.js";

const appDiv = document.getElementById("content");
let routeRequestId = 0;

// Available routes
const routes = {
    "#/": Views.getLandingPage,
    "#/campaign": Views.getAllCampaigns,
    "#/campaignId" : Views.getCampaign,
    "#/createCampaign": Views.getCreateCampaignForm,

    // Fills edit form of an existing campaign, with the latest data saved
    "#/editCampaign": async (params) => {
        const campaignId = params.get("campaignId");
        const response = await fetch(`http://localhost:8080/campaign/${campaignId}`);

        if (!response.ok) {
            throw new Error("Could not fetch campaign");
        }

        const campaign = await response.json();

        return Views.getEditCampaignForm(campaign);
    }
};

async function handleRoute() {
    const fullHash = window.location.hash === "#"
        ? "#/"
        : window.location.hash || "#/";

    const requestId = ++routeRequestId;

    let [path, queryString] = fullHash.split("?");
    const params = new URLSearchParams(queryString || "");

    // Edit campaign route
    if (path.startsWith("#/editCampaign/")) {
        params.set(
            "campaignId",
            decodeURIComponent(path.substring("#/editCampaign/".length))
        );
        path = "#/editCampaign";
    }

    // Campaign details route
    if (path.startsWith("#/campaign/")) {
        params.set(
            "campaignId",
            decodeURIComponent(path.substring("#/campaign/".length))
        );
        path = "#/campaignId";
    }

    const renderView = routes[path];

    if (!renderView) {
        appDiv.innerHTML = "<h1>404 - Page not found</h1>";
        return;
    }

    appDiv.innerHTML = "<p>Loading page...</p>";

    let content;

    try {
        if (path === "#/campaignId") {
            content = await renderView(params.get("campaignId"));
        } else {
            content = await renderView(params);
        }
    } catch (err) {
        console.error("Route failed:", fullHash, err);
        content = "<p>Something went wrong loading this page.</p>";
    }

    const currentHash = window.location.hash === "#"
        ? "#/"
        : window.location.hash || "#/";

    if (requestId !== routeRequestId || fullHash !== currentHash) {
        return;
    }

    appDiv.innerHTML = content;
}

// Start router
function setupHashRouting() {
    window.addEventListener("hashchange", handleRoute);
    window.addEventListener("load", handleRoute);
}

export { setupHashRouting, handleRoute };
