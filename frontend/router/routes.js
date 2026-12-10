import * as Views from "../views/views.js";

export const routes = [

    {
        pattern: /^#\/$/,
        view: Views.getLandingPage
    },

    {
        pattern: /^#\/campaign\/create$/,
        view: Views.renderCreateCampaign
    },

    {
        pattern: /^#\/campaign\/(\d+)$/,
        view: Views.getCampaign,
        params: ["campaignId"]
    },

    {
        pattern: /^#\/campaign\/(\d+)\/edit$/,
        view: Views.renderEditCampaign,
        params: ["campaignId"]
    },

    {
        pattern: /^#\/campaign\/(\d+)\/articles\/create$/,
        view: Views.getCreateArticle,
        params: ["campaignId"]
    },

    {
        pattern: /^#\/campaign\/(\d+)\/articles\/(\d+)$/,
        view: Views.getArticle,
        params: ["campaignId", "articleId"]
    },

    {
        pattern: /^#\/campaign\/(\d+)\/articles\/(\d+)\/edit$/,
        view: Views.getEditArticle,
        params: ["campaignId", "articleId"]
    },


    {
        pattern: /^#\/login$/,
        view: Views.getLoginForm,
        afterRender: Views.renderLoginForm
    },
];