import { findRoute } from "./routeMatcher.js";
import { HttpError } from "../errors/error.js";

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

        const currentHash =
            window.location.hash === "#"
                ? "#/"
                : window.location.hash || "#/";

        if (
            requestId !== routeRequestId ||
            currentHash !== fullHash
        ) {
            return;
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