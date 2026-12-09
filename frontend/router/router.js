import * as Views from "../views/views.js";
import * as SetupHandlers from "../components/campaign/campaign-forms/campaign-form-handlers.js"
import { setupLoginForm } from "../components/login/login-form-handlers.js";
import {getCampaign as fetchCampaign, getLoggedIn, isLoggedIn} from "../api.js";
import { setupNavbarHandlers } from "../components/navbar/navbar-form-handlers.js";

const appDiv = document.getElementById("content");
let routeRequestId = 0;

// Available routes
const routes = {
    "#/login": Views.getLogin,
    "#/": Views.getLandingPage,
    "#/campaign": Views.getAllCampaigns,
    "#/campaignId" : Views.getCampaign,
    "#/createCampaign": Views.getCreateCampaignForm,
    "#/editCampaign": Views.getEditCampaign,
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
        const loggedIn = await isLoggedIn();

        if (!loggedIn) {
            window.location.hash = "#/login";
            return;
        }

        const id = path.split("/")[2];

        params.set("campaignId", id);
        path = "#/editCampaign";
    }
    // Create campaign route
    if (path === "#/createCampaign") {
        const loggedIn = await isLoggedIn();

        if (!loggedIn) {
            window.location.hash = "#/login";
            return;
        }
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
    let campaignTitle = "";
    try {
        if (path === "#/campaignId" || path === "#/editCampaign") {
            content = await renderView(params.get("campaignId"));
            const campaign = await fetchCampaign(params.get("campaignId"));
            campaignTitle = campaign.title;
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
    const navbarState = getLoggedIn() ? "loggedIn": "loggedOut";

    appDiv.innerHTML = Views.getNavbarView(navbarState, campaignTitle) + content;

    setupNavbarHandlers();


    // Login
    if (path === "#/login") {
        setupLoginForm();
    }

    if (path === "#/createCampaign") {
        SetupHandlers.setupCreateCampaignForm();
    }

    if (path === "#/editCampaign") {
        const campaignId = params.get("campaignId");

        SetupHandlers.setupEditCampaignForm(campaignId);
        SetupHandlers.setupDeleteCampaignButton(campaignId);
    }
}

// Start router
function setupHashRouting() {
    window.addEventListener("hashchange", handleRoute);
    window.addEventListener("load", handleRoute);
}

export { setupHashRouting, handleRoute };


