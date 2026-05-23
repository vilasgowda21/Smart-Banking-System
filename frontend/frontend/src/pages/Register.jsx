import { useState } from "react";

import { registerUser }
from "../services/api";

function Register({ goToLogin }) {

    const [username, setUsername] =
        useState("");

    const [password, setPassword] =
        useState("");

    const [message, setMessage] =
        useState("");

    async function handleRegister() {

        const response =
            await registerUser(
                username,
                password
            );

        setMessage(response);
    }

    return (

        <div className="main-container">

            <div className="card">

                <div className="logo">
                    🏦
                </div>

                <h1 className="title">
                    Smart Bank
                </h1>

                <p className="subtitle">
                    Create your secure account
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
                    onClick={handleRegister}
                >
                    Register
                </button>

                <p className="message">
                    {message}
                </p>

                <p className="bottom-text">
                    Already have an account?
                    <span
                        className="link-btn"
                        onClick={goToLogin}
                    >
                        {' '}Login
                    </span>
                </p>

            </div>

        </div>
    );
}

export default Register;