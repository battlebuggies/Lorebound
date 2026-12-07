
export function getLoginForm() {
    return `
        <div class="login-page">
            <div class="login-container">
                <h1>Welcome Back</h1>
                <p class="login-subtitle">
                    Your next adventure awaits.
                </p>

                <form class="login-form" id="login-form">
                    <label>
                        Username
                        <input
                            type="text"
                            name="username"
                            placeholder="Enter your username"
                            required
                        >
                    </label>

                    <label>
                        Password
                        <input
                            type="password"
                            name="password"
                            placeholder="Enter your password"
                            required
                        >
                    </label>

                    <button type="submit">Enter Lorebound</button>
                </form>
            </div>
        </div>
    `;
}
