let type = "";

async function setupCreateArticle(type) {

    const response = await fetch(
        `http://localhost:8080/article-types/${encodeURIComponent(type)}/fields`
    );

    if (!response.ok) {
        throw new Error("Could not load template fields");
    }

    return await response.json();
}

export async function getCreateArticle(params) {
    const type = (params.get("type") ?? "")
        .replace("/", "")
        .toLowerCase();

    const articleFields = await setupCreateArticle(type);

    console.log("Template fields:", articleFields);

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

const typeFormField = document.getElementById("type-input");

// Take the type from the url and inject it into the form for submission
typeFormField.value = type;





export function setupCreateArticleForm() {
    const form = document.querySelector(".article-creation-form");

    if (!form) {
        return;
    }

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
            console.log(articleId);


            window.location.hash = `#/editArticle/${encodeURIComponent(articleId)}`;

        } catch (error) {
            console.error(error);
            alert("Failed to create article.");
        }
    });

}

const form = document.querySelector(".article-creation-form");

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