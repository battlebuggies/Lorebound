
import * as Views from "../views/views.js";
import * as SetupHandlers from "../components/campaign/campaign-forms/campaign-form-handlers.js";

import { setupLoginForm } from "../components/login/login-form-handlers.js";
import { setupNavbarHandlers } from "../components/navbar/navbar-form-handlers.js";

import {
    getCampaign as fetchCampaign,
    setLoggedIn,
    isLoggedIn
} from "../api.js";

const appDiv = document.getElementById("content");
let routeRequestId = 0;

// Available routes
const routes = {
    "#/": Views.getLandingPage,
    "#/login": Views.getLogin,

    // Campaign routes
    "#/campaign": Views.getAllCampaigns,
    "#/campaignId": Views.getCampaign,
    "#/createCampaign": Views.getCreateCampaignForm,
    "#/editCampaign": Views.getEditCampaign,

    // Article routes
    "#/createArticle": Views.getCreateArticle,
    "#/viewArticle": Views.getArticle,
    "#/editArticle": Views.getEditArticle
};

const protectedRoutes = [
    "#/createCampaign",
    "#/editCampaign",
    "#/createArticle",
    "#/editArticle"
];

function getCurrentHash() {
    return window.location.hash === "#"
        ? "#/"
        : window.location.hash || "#/";
}

async function handleRoute() {
    const fullHash = getCurrentHash();
    const requestId = ++routeRequestId;

    let [path, queryString] = fullHash.split("?");
    const params = new URLSearchParams(queryString || "");

    // Edit campaign
    if (path.startsWith("#/editCampaign/")) {
        params.set(
            "campaignId",
            decodeURIComponent(
                path.substring("#/editCampaign/".length)
            )
        );

        path = "#/editCampaign";
    }

    // Campaign details
    if (path.startsWith("#/campaign/")) {
        params.set(
            "campaignId",
            decodeURIComponent(
                path.substring("#/campaign/".length)
            )
        );

        path = "#/campaignId";
    }

    // Create article
    if (path.startsWith("#/createArticle/")) {
        params.set(
            "type",
            decodeURIComponent(
                path.substring("#/createArticle/".length)
            ).toLowerCase()
        );

        path = "#/createArticle";
    }

    // Edit article
    if (path.startsWith("#/editArticle/")) {
        params.set(
            "id",
            decodeURIComponent(
                path.substring("#/editArticle/".length)
            )
        );

        path = "#/editArticle";
    }

    // View article
    if (path.startsWith("#/viewArticle/")) {
        params.set(
            "id",
            decodeURIComponent(
                path.substring("#/viewArticle/".length)
            )
        );

        path = "#/viewArticle";
    }

    const renderView = routes[path];

    if (!renderView) {
        appDiv.innerHTML = "<h1>404 - Page not found</h1>";
        return;
    }

    appDiv.innerHTML = "<p>Loading page...</p>";

    // Verify authentication
    const loggedIn = await isLoggedIn();

    if (
        requestId !== routeRequestId ||
        fullHash !== getCurrentHash()
    ) {
        return;
    }

    setLoggedIn(loggedIn);

    // Protect routes that require authentication
    if (protectedRoutes.includes(path) && !loggedIn) {
        window.location.hash = "#/login";
        return;
    }

    let content;
    let campaignTitle = "";
    let renderSuccessful = false;

    try {
        if (
            path === "#/campaignId" ||
            path === "#/editCampaign"
        ) {
            const campaignId = params.get("campaignId");

            content = await renderView(campaignId);

            const campaign = await fetchCampaign(campaignId);
            campaignTitle = campaign.title;
        } else {
            content = await renderView(params);
        }

        renderSuccessful = true;

    } catch (err) {
        console.error("Route failed:", fullHash, err);

        content = "<p>Something went wrong loading this page.</p>";
    }

    // Prevent outdated requests from rendering
    if (
        requestId !== routeRequestId ||
        fullHash !== getCurrentHash()
    ) {
        return;
    }

    const navbarState = loggedIn
        ? "loggedIn"
        : "loggedOut";

    appDiv.innerHTML =
        Views.getNavbarView(navbarState, campaignTitle) +
        content;

    setupNavbarHandlers();

    if (!renderSuccessful) {
        return;
    }

    // Login handlers
    if (path === "#/login") {
        setupLoginForm();
    }

    // Campaign handlers
    if (path === "#/createCampaign") {
        SetupHandlers.setupCreateCampaignForm();
    }

    if (path === "#/editCampaign") {
        const campaignId = params.get("campaignId");

        SetupHandlers.setupEditCampaignForm(campaignId);
        SetupHandlers.setupDeleteCampaignButton(campaignId);
    }

    // Article action bar
    if (path === "#/campaignId" && loggedIn) {
        Views.getActionBarItems(params.get("campaignId"));
    }

    // Article handlers
    if (path === "#/createArticle") {
        Views.setupCreateArticleForm();
    }

    if (
        path === "#/editArticle" &&
        document.getElementById("article-edit-form")
    ) {
        await Views.setupEditArticle(params);
    }
}

// Start router
function setupHashRouting() {
    window.addEventListener("hashchange", handleRoute);
    window.addEventListener("load", handleRoute);
}

export { setupHashRouting, handleRoute };
