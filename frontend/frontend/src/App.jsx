import { useState }
from "react";

import Login
from "./pages/Login";

import Register
from "./pages/Register";

import Dashboard
from "./pages/Dashboard";

import "./styles/style.css";

function App() {

    const [currentPage,
        setCurrentPage] =
        useState("login");

    const [username,
        setUsername] =
        useState("");

    // LOGIN SUCCESS
    function handleLogin(user) {

        console.log(
            "Login Success"
        );

        setUsername(user);

        setCurrentPage(
            "dashboard"
        );
    }

    // LOGOUT
    function logout() {

        setCurrentPage(
            "login"
        );
    }

    return (

        <>

            {
                currentPage ===
                "login"

                ?

                <Login

                    goToRegister={() =>
                        setCurrentPage(
                            "register"
                        )
                    }

                    onLogin={
                        handleLogin
                    }
                />

                :

                currentPage ===
                "register"

                ?

                <Register
                    goToLogin={() =>
                        setCurrentPage(
                            "login"
                        )
                    }
                />

                :

                <Dashboard
                    username={username}
                    logout={logout}
                />
            }

        </>

    );
}

export default App;