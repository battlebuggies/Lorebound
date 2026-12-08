import {
    getUser as fetchUser
} from "../../api.js";

import { getUserEditForm } from "/user-edit-form.js";

// Fetches existing admin data for the edit form
export async function getEditUser() {
    const user = await fetchUser();

    return getUserEditForm(user);
}

// Displays the admin account
export async function getUser() {
    const user = await fetchUser();

    return `
        <h1>Admin Account</h1>

        <div class="user-details">
            <h2>${user.username}</h2>

            <a href="#/editUser">Edit Account</a>
        </div>
    `;
}
