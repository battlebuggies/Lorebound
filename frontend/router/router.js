import { findRoute } from "./routeMatcher.js";
import { HttpError } from "../errors/error.js";
import { setupNavbarHandlers } from "../components/navbar/navbar-form-handlers.js";
import {getLoggedIn, isLoggedIn} from "../api.js";


const appDiv = document.getElementById("content");

let routeRequestId = 0;

async function handleRoute() {

    const fullHash =
        window.location.hash === "#"
            ? "#/"
            : window.location.hash || "#/";

    const requestId = ++routeRequestId;

    const [path, queryString] = fullHash.split("?");

    const route = findRoute(path);

    if (!route) {
        appDiv.innerHTML = "<h1>404 - Page not found</h1>";
        return;
    }

    const params = route.params;

    const queryParams =
        new URLSearchParams(queryString || "");

    for (const [key, value] of queryParams.entries()) {
        params.set(key, value);
    }

    try {

        await route.view(params);

        if (route.afterRender) {
            route.afterRender();
        }

    } catch (err) {

        if (
            err instanceof HttpError &&
            err.status === 403
        ) {
            appDiv.innerHTML =
                "<h1>403 - Forbidden</h1>";
            return;
        }

        console.error(err);

        appDiv.innerHTML =
            "<p>Something went wrong.</p>";
    }
}

function setupHashRouting() {
    window.addEventListener("hashchange", handleRoute);
    window.addEventListener("load", handleRoute);
}

export {
    setupHashRouting,
    handleRoute
};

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