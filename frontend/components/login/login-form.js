export function getLoginForm() {
    return `
        <h1>Log in</h1>

        <form id="login-form">
            <label for="username">Username</label>
            <input
                type="text"
                id="username"
                required
            >

            <label for="password">Password</label>
            <input
                type="password"
                id="password"
                required
            >

            <button type="submit">Log in</button>
        </form>

        <p id="login-error"></p>
    `;
}