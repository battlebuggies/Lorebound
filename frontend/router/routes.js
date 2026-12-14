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
        pattern: /^#\/campaign\/(\d+)\/article\/create\/([^/]+)$/,
        view: Views.renderCreateArticleForm,
        params: ["campaignId", "articleType"]
    },

    {
        pattern: /^#\/campaign\/(\d+)\/article\/(\d+)$/,
        view: Views.getArticle,
        params: ["campaignId", "articleId"]
    },

    {
        pattern: /^#\/campaign\/(\d+)\/article\/(\d+)\/edit$/,
        view: Views.renderEditArticle,
        params: ["campaignId", "articleId"]
    },


    {
        pattern: /^#\/log$/,
        view: Views.getCreateSessionLogForm,
        afterRender: Views.setupSessionLogForm
    },


    {
        pattern: /^#\/login$/,
        view: Views.getLoginForm,
        afterRender: Views.renderLoginForm
    },
];