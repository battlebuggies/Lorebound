export function getCampaignFormHTML(mode = "create"){
    const isEdit = mode === "edit";
    return `
        <h1 id="header">${isEdit ? "Edit campaign" : "Create campaign"}<h1>
        <form id="edit-campaign-form" class="form">
            <p><label> Title: <input required type="text" id="campaign-title"></label></p>
            <p><label> Description: <textarea id="campaign-description"></textarea></label></p>
            <p><label> Banner URL: <input id="campaign-banner" type="url"></label></p>
        
            <button type="submit">${isEdit ? "Save changes" : "Create"}</button>
            <button id="back-btn"> back </button>
        </form>    
           
    `;
}

