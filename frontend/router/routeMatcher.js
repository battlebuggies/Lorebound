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

        //afterRender added for the loginform
        return {
            view: route.view,
            params,
            afterRender: route.afterRender
        };
    }

    return null;
}