let type = "";

function setupCreateArticle() {
    let path = window.location.hash;
    type = decodeURIComponent(
            path.substring('#/createArticle'.length)).toLowerCase();
    type = type.replace("/", "");

    let articleFields = new Map();
    //TODO: populate the articleFields map with articleType and its associated fieldValue
    //NOTE: Make sure that articleType is a small letter
    articleFields.set("item", ["Damage", "Item Type", "Skill Level"])
    articleFields.set("organization", ["Name", "Guild Hall", "Dungeon"]);
    articleFields.set("religion", ["God", "Patron Saint", "Type"]);
    articleFields.set("monster", ["Beast", "Appearance", "Habitat", "Behaviour"]);

    return articleFields.get(type);
}

export function getCreateArticle() {
    let articleFields = setupCreateArticle();
    return `
    <form action="http://localhost:8080/create-article"
      method="post"
      class="article-creation-form">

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

  <input type="hidden" name="campaignId" id="campaignId" value="1">
  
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
  
${articleFields.map((templateField, index) =>
        `<div class="form">
        <label for="field-${index}">${templateField}</label>
        <input type="text"
               name="fields"
               id="field-${index}">
    </div>`
    ).join("")}

  <div class="form">
    <input type="submit" value="Create article" />
  </div>
</form>`
}

