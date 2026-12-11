import {navBar} from "./navbar-form.js";

export function getNavbarView(mode = "loggedOut", campaignTitle) {
     return navBar(mode, campaignTitle);
}