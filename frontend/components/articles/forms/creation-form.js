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