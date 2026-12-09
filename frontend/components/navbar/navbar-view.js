import {navBar} from "./navbar-form.js";
import {getCampaign as fetchCampaign} from "../../api.js";
export function getNavbarView(mode = "loggedOut", campaignTitle) {
     return navBar(mode, campaignTitle);
}