export function getUserEditForm(user) {
    return `
        <form id="user-edit-form">

            <label for="username">Username</label>
            <input
                type="text"
                id="username"
                value="${user.username}"
                required
            >

            <label for="password">New Password</label>
            <input
                type="password"
                id="password"
                placeholder="Leave blank to keep current password"
            >

            <button type="submit">Save Changes</button>

            <p id="user-edit-message"></p>

        </form>
    `;
}
