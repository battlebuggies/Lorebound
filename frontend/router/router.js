// Router file
//
//
//
// 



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

    if (fullHash === '#/create') {
        Searchbar.setupBookingSearch();
    }
    if (fullHash === '#/employeeManagement') {
        EmployeeManagement.setupEmployeeManagement(handleRoute);
    }
    if (fullHash === '#/auditoriumStatus') {
        AuditoriumManagement.setupAuditoriumManagement(handleRoute);
    }
    }

const routes = {
/': Views.getHomePage,
    '#/': Views.getLogout
}

function setupHashRouting() {
    window.addEventListener('hashchange', handleRoute);
    window.addEventListener('load', handleRoute);
    appDiv.addEventListener('click', function (event) {
        if (window.location.hash.startsWith('#/seats')) {
            SeatPicker.handleSeatPickerClick(event);
        }
    })
    appDiv.addEventListener('submit', function (event) {
        if (event.target.id === 'checkout-form') {
            Checkout.handleCheckoutSubmit(event);
        }
    })
}

