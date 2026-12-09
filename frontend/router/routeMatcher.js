import { routes } from "./routes.js";

export function findRoute(path) {

    for (const route of routes) {

        const match = path.match(route.pattern);

        if (!match) {
            continue;
        }

        const params = new URLSearchParams();

        route.params?.forEach((name, index) => {

            params.set(
                name,
                match[index + 1]
            );
        });

        return {
            view: route.view,
            params
        };
    }

    return null;
}