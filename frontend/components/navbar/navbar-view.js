import { navBar } from "navbar-form.js";

export function getNavbarView(mode = "loggedOut", campaignTitle = "") {
    console.log("I am in getNavbarView")
    navBar(mode, campaignTitle);
}