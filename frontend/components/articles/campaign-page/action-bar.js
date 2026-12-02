
// Takes the textcontent of the button pressed and injects it in the url and trims to remove
// %20 in url
document.querySelectorAll("#action-bar .action-bar-item").forEach(item =>
{
    item.addEventListener("click", () => {
        location.href = "../forms/creation-form.html?type=" + item.textContent.trim();
    })
})

// lorebound.com/#openArticle{articleType}

function getActionBar() {
    createActionBarItem()
    const html =
        `<div id="action-bar"></div>`;
    return html;
}

function createActionBarItem() {
    const parentDiv = document.getElementById("action-bar")
    //HardCoded list of Articles:
    const articles = new Map();
    articles.set("Item", "../icons/swords.svg");
    articles.set("Organization", "../icons/org.svg");
    articles.set("Religion", "../icons/church.svg");
    articles.set("Monster", "../icons/skull.svg");

    //TODO: Make this fetch from Database
    const articlesFromDatabase = ["Item", "Organization", "Religion", "Monster"];

    articlesFromDatabase.forEach((articleElement)=>{
        let imageElement = document.createElement("img");
        imageElement.src = articles.get(articleElement);
        imageElement.className = "action-bar-img";
        let buttonElement = document.createElement("button");
        buttonElement.className = "action-bar-item";
        let paragraphElement = document.createElement("p");
        paragraphElement.textContent = articleElement;
        buttonElement.appendChild(imageElement);
        buttonElement.appendChild(paragraphElement);
        parentDiv.appendChild(buttonElement);
    });
}
