
// lorebound.com/#openArticle{articleType}
const appDiv = document.getElementById("content");

export function getActionBarItems() {
    const actionBar = document.createElement("div");
    actionBar.id = "action-bar";
    appDiv.appendChild(actionBar);

    const parentDiv = document.getElementById("action-bar")
    //HardCoded list of Articles:
    const articles = new Map();
    articles.set("Item", "./components/articles/icons/swords.svg");
    articles.set("Organization", "./components/articles/icons/org.svg");
    articles.set("Religion", "./components/articles/icons/church.svg");
    articles.set("Monster", "./components/articles/icons/skull.svg");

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
    // Takes the textcontent of the button pressed and injects it in the url and trims to remove
    // %20 in url
    document.querySelectorAll("#action-bar .action-bar-item").forEach(item =>
    {
        item.addEventListener("click", () => {
            let newPath = "#/createArticle/" + item.textContent.trim();
            location.href = newPath;
            //location.href = "../forms/creation-form.html?type=" + item.textContent.trim();
        })
    })


}

