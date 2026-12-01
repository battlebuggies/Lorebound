// This will be the main entry point into the components 
// Our "Main.js"
// 

// Constants
const appDiv = document.getElementById('content');
let routeRequestId = 0;


// This function will handle the routing and checking the window event for
// for updates when the user clicks any anchor <a></a> tags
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
            content = Views.getForbiddenPage();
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
    if (fullHash === '#/example') {
       // Component.function();
    }
    }

const routes = {
/': Views.getHomePage,
    '#/': Views.functionToRenderTheComponent
}

// This starts the event listener for the hash change and calls handleroute when needed
// Basically we want to handleRoute everytime the route changes 
function setupHashRouting() {
    window.addEventListener('hashchange', handleRoute);
    window.addEventListener('load', handleRoute);
    appDiv.addEventListener('submit', function (event) {
        if (event.target.id === 'checkout-form') {
            Checkout.handleCheckoutSubmit(event);
        }
    })
}

