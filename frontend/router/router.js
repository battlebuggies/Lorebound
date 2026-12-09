// This router exposes two main methods:
// handleRoute() and setupHashRouting()
// The setup starts the event listeners and handleRoute() deals with the paths
import * as Views from "../views/views.js";
import {HttpError} from "../errors/error.js";

// Constants
const appDiv = document.getElementById('content');
let routeRequestId = 0;

async function handleRoute() {
    const fullHash = window.location.hash === '#' ? '#/' : window.location.hash || '#/';
    const requestId = ++routeRequestId;
    let [path, queryString] = fullHash.split('?');
    const params = new URLSearchParams(queryString || '');

    if (path.startsWith("#/createArticle/")) {
        const type = decodeURIComponent(
            path.substring('#/createArticle'.length)).toLowerCase();
            params.set("type", type);
            path = '#/createArticle';
    }
    if (path.startsWith("#/editArticle/")) {
        const articleId = decodeURIComponent(
            path.substring("#/editArticle/".length)
        );
        params.set("id", articleId);
        path = "#/editArticle";
    }
    if (path.startsWith("#/viewArticle/")) {
        const articleId = decodeURIComponent(
            path.substring("#/viewArticle/".length)
        );
        params.set("id", articleId);
        path = "#/viewArticle";
    }
    if (path.startsWith("#/campaign/")) {
        const campaignId = decodeURIComponent(
            path.substring("#/campaign/".length)
        );
        params.set("id", campaignId);
        path = "#/campaign";
    }

    const renderView = routes[path];

    if (!renderView) {
        appDiv.innerHTML = '<h1>404 - Page not found</h1>'
        return;
    }

    appDiv.innerHTML = '<p>Loading page...</p>'
    let content;
    try {
        content = await renderView(params);
    } catch (err) {
        if (err instanceof HttpError && err.status === 403) {
            // content = Views.getForbiddenPage();
        } else {
            console.error('Route failed', fullHash, err);
            content = '<p>Something went wrong loading this page.</p>';
        }
    }

    const currentHash = window.location.hash === '#' ? '#/' : window.location.hash || '#/';
    if (requestId !== routeRequestId || fullHash !== currentHash) {
        return;
    }

    appDiv.innerHTML = content;

    // If the user clicks a specific # path then >
        if (fullHash === '#/') {
            Views.showCampaigns()
        }
        if (path === '#/createArticle') {
            // Add listener to the submit of the form to redirect the user to the article
            Views.setupCreateArticleForm();
        }

        if (path === '#/editArticle' && document.getElementById("article-edit-form")) {
            await Views.setupEditArticle(params);
        }


}
// Lists all campaigns, and can interact with campaign
const routes = {
    '#/': Views.getLandingPage,
    '#/campaign': Views.getCampaign(),
    '#/createArticle': Views.getCreateArticle,
    '#/viewArticle': Views.getArticle,
    '#/editArticle': Views.getEditArticle
}

// This starts the event listener for the hash change and calls handleroute when needed
// Basically we want to handleRoute everytime the route changes
function setupHashRouting() {
    window.addEventListener('hashchange', handleRoute);
    window.addEventListener('load', handleRoute);
}

export {setupHashRouting, handleRoute};

