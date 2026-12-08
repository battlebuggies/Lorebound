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
    const [path, queryString] = fullHash.split('?');
    const params = new URLSearchParams(queryString || '');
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
    //
    if (path === '#/' || path === '#/campaign') {
        await Views.loadCampaigns();
    }

    // I can not use fullHash because it can contain query params
    if (path === '#/log') {
        Views.setupSessionLogForm();
    }


}
// Lists all campaigns, and can interact with campaign
const routes = {
    '#/': Views.getLandingPage,
    '#/campaign': Views.getLandingPage,

    // I wanted to try a new way of passing params
    '#/log': (params) => Views.getCreateSessionLogForm(params.get("campaign_id")),
}

// This starts the event listener for the hash change and calls handleroute when needed
// Basically we want to handleRoute everytime the route changes 
function setupHashRouting() {
    window.addEventListener('hashchange', handleRoute);
    window.addEventListener('load', handleRoute);
}

export {setupHashRouting, handleRoute};

