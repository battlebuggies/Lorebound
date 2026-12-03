const url = new URLSearchParams(window.location.search);
const type = url.get("type").toLowerCase();

const typeFormField = document.getElementById("type-input");

// Take the type from the url and inject it into the form for submission
typeFormField.value = type;

if (type) {
    document.getElementById("form-title").textContent =
        "Create " + type;
}
const form = document.querySelector(".article-creation-form");


function setupEventListener() {
    form.addEventListener("submit", async function (event) {
        event.preventDefault();

        const formData = new URLSearchParams(new FormData(form));

        try {
            const response = await fetch(form.action, {
                method: "POST",
                body: formData
            });

            if (!response.ok) {
                throw new Error("Could not create article");
            }

            const articleId = await response.json();

            window.location.href = `edit-article-form.html?id=${articleId}`;

        } catch (error) {
            console.error(error);
            alert("Failed to create article.");
        }
    });
}



function getCreateArticle() {

    return `
    <form action="http://localhost:8080/create-article"
      method="post"
      class="article-creation-form">

  <h1 id="form-title">Create article</h1>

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
           required
           placeholder="e.g:https://example.com/image.jpg " />
  </div>

  <!-- Javascript vil injecte formen her ved at bruge URLSearchParams
  for at tage pathen (fx localhost:4000/create-article/{type})
  og så smide det ind i inputtens value felt naar formen loades. -->
  <input type="hidden" name="type" id="type-input">

  <input type="hidden" name="campaignId" id="campaignId" value="1">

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

  <div class="form">
    <input type="submit" value="Create article" />
  </div>

</form>
    
    
    
    
    `



}