const url = new URLSearchParams(window.location.search);
const type = url.get("type").toLowerCase();

const typeFormField = document.getElementById("type-input");

// Take the type from the url and inject it into the form for submission
typeFormField.value = type;

if (type) {
    document.getElementById("form-title").textContent =
        "Create " + type;
}

