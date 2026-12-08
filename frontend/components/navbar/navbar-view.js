import { navBar } from "navbar-form.js";

export function getNavbarView(mode = "loggedOut", campaignTitle = "") {
    navBar(mode, campaignTitle);
}