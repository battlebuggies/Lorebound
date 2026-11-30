
// Takes the textcontent of the button pressed and injects it in the url and trims to remove
// %20 in url
document.querySelectorAll("#action-bar .action-bar-item").forEach(item =>
{
    item.addEventListener("click", () => {
        location.href = "../forms/creation-form.html?type=" + item.textContent.trim();
    })
})


