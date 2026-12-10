import {apiGet, apiPost} from "../../../api.js";
let articleFields = [];

async function getCreateArticle(type, campaignId) {

    articleFields = await apiGet(
        `article-types/${encodeURIComponent(type)}/fields`
    );

    return `
    <form class="article-creation-form">

  <h1 id="form-title">Create ${type}</h1>

  <div class="form">
    <label for="title">Enter the title: </label>
    <input type="text"
           name="title"
           id="title"
           required />
  </div>

  <div class="form">
    <label for="imgPath">Enter a link to a image: </label>
    <input type="url"
           name="imgPath"
           id="imgPath"
        
           placeholder="e.g:https://example.com/image.jpg " />
  </div>

  <!-- Javascript vil injecte formen her ved at bruge URLSearchParams
  for at tage pathen (fx localhost:4000/create-article/{type})
  og så smide det ind i inputtens value felt naar formen loades. -->
  <input type="hidden" name="type" id="type-input" value="${type}">

  <input type="hidden" name="campaignId" id="campaignId" value="${campaignId}">
  
  <div class="form">
    <label for="body">Article body:</label>
    <textarea
        name="body"
        id="body"
        rows="10"
        placeholder="Write your article here..."
        required
    ></textarea>
   </div>

  <div class="form">
    <label for="tags">Write tags for the article: </label>
    <input type="text"
           name="tags"
           id="tags"
           placeholder="Magic, legendary, weapon">

    <small>Separate each tag with a comma.</small>

    <!-- Her kan vi injecte en liste af tags fra databasen
    og sætte den ind i feltet som valgmuligheder -->
  </div>
  <div class="form">
    <div class="form-checkbox">
      <input type="checkbox"
             name="isPublished"
             id="isPublished"
             value="true">

      <label for="isPublished">Publish immediately</label>
    </div>
    <small>Leave unchecked to save the article as a draft.</small>
  </div>
  
${articleFields.map((field, index) =>
        `<div class="form">
        <label for="field-${index}">${field.title}</label>

        <input type="hidden"
               name="fields[${index}].templateFieldId"
               value="${field.id}">

        <input type="text"
               name="fields[${index}].value"
               id="field-${index}">
    </div>`
    ).join("")}

  <div class="form">
    <input type="submit" value="Create article" />
  </div>
</form>`
}


export async function renderCreateArticleForm(params) {
    const campaignId = params.get("campaignId");
    const type = decodeURIComponent(params.get("articleType"));

    document.getElementById("content").innerHTML =
        await getCreateArticle(type, campaignId);

    const form = document.querySelector(".article-creation-form");

    if (!form) {
        return;
    }

    form.addEventListener("submit", async function (event) {
        event.preventDefault();

        const article = {
            title: document.getElementById("title").value,
            imgPath: document.getElementById("imgPath").value,
            type: document.getElementById("type-input").value,
            body: document.getElementById("body").value,
            tags: document.getElementById("tags").value,
            campaignId: Number(document.getElementById("campaignId").value),
            isPublished: document.getElementById("isPublished").checked,
            fields: articleFields.map((field, index) => ({
                templateFieldId: field.id,
                value: document.getElementById(`field-${index}`).value
            }))
        };

        try {
            const articleId = await apiPost(
                "create-article",
                article
            );

            window.location.hash = `#/campaign/${campaignId}/article/${encodeURIComponent(articleId)}`;

        } catch (error) {
            console.error(error);
            alert("Failed to create article.");
        }
    });

}
