
import * as Views from "../views/views.js";

import * as SetupHandlers from "../components/campaign/campaign-forms/campaign-form-handlers.js";
import * as LoginHandlers from "../components/login/login-form-handler.js";

const routes = {
    "#/": Views.getLandingPage,
    "#/campaign": Views.getAllCampaigns,
    "#/campaignId": Views.getCampaign,
    "#/createCampaign": Views.getCreateCampaignForm,
    "#/editCampaign": Views.getEditCampaign,
    "#/login": Views.getLoginForm
};

async function renderView(path, params) {
    const view = routes[path];

    if (!view) {
        return "<h1>Page not found</h1>";
    }

    return await view(params);
}

async function handleRoute() {
    const hash = window.location.hash || "#/";

    const parts = hash.split("/");
    let path = hash;
    const params = new URLSearchParams();

    if (parts[1] === "campaign" && parts[2]) {
        path = "#/campaignId";
        params.set("campaignId", parts[2]);
    }

    if (parts[1] === "editCampaign" && parts[2]) {
        path = "#/editCampaign";
        params.set("campaignId", parts[2]);
    }

    let content;

    if (path === "#/campaignId" || path === "#/editCampaign") {
        content = await renderView(path, params.get("campaignId"));
    } else {
        content = await renderView(path);
    }

    document.getElementById("content").innerHTML = content;

    if (path === "#/login") {
        LoginHandlers.setupLoginForm();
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

export function setupHashRouting() {
    window.addEventListener("hashchange", handleRoute);
    handleRoute();

}
