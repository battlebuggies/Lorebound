//Crud functions imported from api

import {
    createCampaign,
    deleteCampaign,
    updateCampaign
} from "../../../api.js";


// POST, PUT DELETE btn functions

//CREATE
export function setupCreateCampaignForm() {
    const form = document.getElementById("create-campaign-form");

    if (!form) return;

    form.addEventListener("submit", async (event) => {
        event.preventDefault();

        // Read values from the form, to create a campaign object in JSON, and throws any errors. If successful -> #/campaign
        const campaign = {
            title: document.getElementById("campaign-title").value.trim(),
            description: document.getElementById("campaign-description").value.trim(),
            bannerPath: document.getElementById("campaign-banner-url").value.trim()
        };

        try {
            await createCampaign(campaign);
            window.location.hash = "#/campaign";
        } catch (error) {
            console.error("Create failed:", error);
            alert("Could not create campaign: " + error.message);
        }
    });
}

// UPDATE uses the updateforms from id
export function setupEditCampaignForm(campaignId) {
    const form = document.getElementById("edit-campaign-form");

    if (!form) return;

    form.addEventListener("submit", async (event) => {
        event.preventDefault();

        const campaign = {
            title: document.getElementById("campaign-title").value.trim(),
            description: document.getElementById("campaign-description").value.trim(),
            bannerPath: document.getElementById("campaign-banner-url").value.trim()
        };

        try {
            await updateCampaign(campaign, campaignId);

            window.location.hash = "#/campaign";
        } catch (error) {
            console.error("Update failed:", error);
            alert("Could not update campaign: " + error.message);
        }
    });
}
// DELETE function for btn,
export function setupDeleteCampaignButton(campaignId) {
    const deleteButton = document.getElementById("delete-campaign-btn");

    if (!deleteButton) return;

    deleteButton.addEventListener("click", async () => {
        const confirmed = confirm("Are you sure you want to delete this campaign?");

        if (!confirmed) return;

        try {
            await deleteCampaign(campaignId);

            window.location.hash = "#/campaign";
        } catch (error) {
            console.error("Delete failed:", error);
            alert("Could not delete campaign: " + error.message);
        }
    });
}