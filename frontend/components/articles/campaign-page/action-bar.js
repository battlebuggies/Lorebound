
export function getActionBarItems(campaignId) {
    const appDiv = document.getElementById("content");

    const actionBar = document.createElement("div");
    actionBar.id = "action-bar";

    appDiv.appendChild(actionBar);

    const articles = new Map();

    articles.set("Item", "./components/articles/icons/swords.svg");
    articles.set("Organization", "./components/articles/icons/org.svg");
    articles.set("Religion", "./components/articles/icons/church.svg");
    articles.set("Monster", "./components/articles/icons/skull.svg");

    // TODO: Make this fetch from Database
    const articlesFromDatabase = [
        "Item",
        "Organization",
        "Religion",
        "Monster"
    ];

    articlesFromDatabase.forEach(articleElement => {
        const imageElement = document.createElement("img");
        imageElement.src = articles.get(articleElement);
        imageElement.className = "action-bar-img";

        const buttonElement = document.createElement("button");
        buttonElement.className = "action-bar-item";

        const paragraphElement = document.createElement("p");
        paragraphElement.textContent = articleElement;

        buttonElement.appendChild(imageElement);
        buttonElement.appendChild(paragraphElement);

        buttonElement.addEventListener("click", () => {
            const type = articleElement.toLowerCase();

            window.location.hash =
                `#/createArticle/${encodeURIComponent(type)}` +
                `?campaignId=${encodeURIComponent(campaignId)}`;
        });

        actionBar.appendChild(buttonElement);
    });

    return actionBar;
}
