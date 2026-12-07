
import {
    createCampaign,
    updateCampaign,
    deleteCampaign
} from "../../../api.js";

export function setupCreateCampaignForm() {
    const form = document.getElementById("create-campaign-form");

    if (!form) return;

    form.addEventListener("submit", handleCreateCampaign);
}

async function handleCreateCampaign(event) {
    event.preventDefault();

    const form = event.currentTarget;

    const campaign = {
        title: form.elements["title"].value,
        description: form.elements["description"].value,
        bannerPath: form.elements["bannerPath"].value
    };

    try {
        await createCampaign(campaign);
        window.location.hash = "#/campaign";
    } catch (error) {
        console.error(error);
        alert("Could not create campaign");
    }
}

export function setupEditCampaignForm(id) {
    const form = document.getElementById("edit-campaign-form");

    if (!form) return;

    form.addEventListener("submit", async event => {
        event.preventDefault();

        const campaign = {
            title: form.elements["title"].value,
            description: form.elements["description"].value,
            bannerPath: form.elements["bannerPath"].value
        };

        try {
            await updateCampaign(campaign, id);
            window.location.hash = `#/campaign/${id}`;
        } catch (error) {
            console.error(error);
            alert("Could not update campaign");
        }
    });
}

export function setupDeleteCampaignButton(id) {
    const button = document.getElementById("delete-campaign-button");

    if (!button) return;

    button.addEventListener("click", async () => {
        const confirmed = confirm("Are you sure you want to delete this campaign?");

        if (!confirmed) return;

        try {
            await deleteCampaign(id);
            window.location.hash = "#/campaign";
        } catch (error) {
            console.error(error);
            alert("Could not delete campaign");
        }
    });
}
