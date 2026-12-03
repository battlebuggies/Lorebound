export function getCampaignFormHTML(mode = "create") {
    const isEdit = mode === "edit";
    return `
        <h1 id="header">${isEdit ? "Edit campaign" : "Create campaign"}</h1>
        <form id="campaign-form" class="form">
            <p><label> Title: <input required type="text" id="campaign-title"></label></p>
            <p><label> Description: <textarea id="campaign-description"></textarea></label></p>
            <p><label> Banner URL: <input id="campaign-banner" type="url"></label></p>
        
            <button type="submit">${isEdit ? "Save changes" : "Create"}</button>
            <button type="button" id="back-btn"> back </button>
            
<!--         Uses the condition isEdit or Create to hide or show the btn-->
            ${isEdit ? '<button type="button" id="delete-campaign-btn">Delete Campaign</button>' : ''}        
</form>    
        
    `;
}

export function fillCampaignForm(campaign = {}) {
    document.getElementById("campaign-title").value = campaign.title ?? "";
    document.getElementById("campaign-description").value = campaign.description ?? "";
    document.getElementById("campaign-banner").value = campaign.bannerPath ?? "";
}

export function readCampaignForm() {
    return {
        title: document.getElementById("campaign-title").value.trim(),
        description: document.getElementById("campaign-description").value.trim(),
        bannerPath: document.getElementById("campaign-banner").value.trim(),
    };
}