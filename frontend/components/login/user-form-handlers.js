
import { getUser, updateUser } from "../../api.js";

export function setupUserEditForm() {
    const form = document.getElementById("user-edit-form");

    if (!form) return;

    loadUserDetails();

    form.addEventListener("submit", handleUserUpdate);
}

async function loadUserDetails() {
    try {
        const user = await getUser();

        document.getElementById("username").value = user.username;

    } catch (error) {
        console.error("Could not load user:", error);
    }
}

async function handleUserUpdate(event) {
    event.preventDefault();

    const username = document.getElementById("username").value;
    const password = document.getElementById("password").value;

    try {
        await updateUser({ username, password });

        document.getElementById("user-edit-message").textContent =
            "Account updated successfully.";

        document.getElementById("password").value = "";

    } catch (error) {
        console.error("User update error:", error);

        document.getElementById("user-edit-message").textContent =
            "Could not update account.";
    }
}
