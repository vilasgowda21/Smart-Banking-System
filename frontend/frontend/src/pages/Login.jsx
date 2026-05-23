import { useState } from "react";

import { loginUser }
from "../services/api";

function Login({
    goToRegister,
    onLogin
}) {

    const [username, setUsername] =
        useState("");

    const [password, setPassword] =
        useState("");

    const [message, setMessage] =
        useState("");

    async function handleLogin() {

        const response =
            await loginUser(
                username,
                password
            );

        setMessage(response);

        console.log(response);

        // Redirect To Dashboard
        if(
            response.trim() ===
            "Login Successful"
        ) {

            onLogin(username);
        }
    }

    return (

        <div className="main-container">

            <div className="card">

                <div className="logo">
                    🔐
                </div>

                <h1 className="title">
                    Welcome Back
                </h1>

                <p className="subtitle">
                    Login to continue banking
                </p>

                <div className="input-group">

                    <label className="input-label">
                        Username
                    </label>

                    <input
                        type="text"
                        placeholder="Enter username"
                        className="input-field"
                        value={username}
                        onChange={(e) =>
                            setUsername(
                                e.target.value
                            )
                        }
                    />
                </div>

                <div className="input-group">

                    <label className="input-label">
                        Password
                    </label>

                    <input
                        type="password"
                        placeholder="Enter password"
                        className="input-field"
                        value={password}
                        onChange={(e) =>
                            setPassword(
                                e.target.value
                            )
                        }
                    />
                </div>

                <button
                    className="primary-btn"
                    onClick={handleLogin}
                >
                    Login
                </button>

                <p className="message">
                    {message}
                </p>

                <p className="bottom-text">

                    Don't have an account?

                    <span
                        className="link-btn"
                        onClick={goToRegister}
                    >
                        {" "}Register
                    </span>

                </p>

            </div>

        </div>
    );
}

export default Login;