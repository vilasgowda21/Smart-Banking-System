import { useEffect, useState }
from "react";

function Dashboard({
    username,
    logout
}) {

    const [balance, setBalance] =
        useState("");

    const [amount, setAmount] =
        useState("");

    const [message, setMessage] =
        useState("");

    const [transactions,
        setTransactions] =
        useState("");

    const [showTransactions,
        setShowTransactions] =
        useState(false);

    // LOAD BALANCE
    async function loadBalance() {

        const response =
            await fetch(
                "http://127.0.0.1:8080/balance"
            );

        const data =
            await response.text();

        setBalance(
            data.replace(
                "Current Balance : ",
                ""
            )
        );
    }

    // LOAD TRANSACTIONS
    async function loadTransactions() {

        const response =
            await fetch(
                "http://127.0.0.1:8080/transactions"
            );

        const data =
            await response.text();

        setTransactions(data);
    }

    // DEPOSIT
    async function depositMoney() {

        if(amount === "") {

            setMessage(
                "Enter amount"
            );

            return;
        }

        await fetch(
            "http://127.0.0.1:8080/deposit",
            {
                method: "POST",

                headers: {
                    "Content-Type":
                    "text/plain"
                },

                body: amount
            }
        );

        setMessage(
            "Money Deposited Successfully"
        );

        loadBalance();

        setAmount("");
    }

    // WITHDRAW
    async function withdrawMoney() {

        if(amount === "") {

            setMessage(
                "Enter amount"
            );

            return;
        }

        // CHECK BALANCE
        if(
            parseFloat(amount)
            >
            parseFloat(balance)
        ) {

            setMessage(
                "Insufficient Balance"
            );

            return;
        }

        await fetch(
            "http://127.0.0.1:8080/withdraw",
            {
                method: "POST",

                headers: {
                    "Content-Type":
                    "text/plain"
                },

                body: amount
            }
        );

        setMessage(
            "Money Withdrawn Successfully"
        );

        loadBalance();

        setAmount("");
    }

    // SHOW HISTORY
    async function handleTransactions() {

        if(!showTransactions) {

            await loadTransactions();
        }

        setShowTransactions(
            !showTransactions
        );
    }

    useEffect(() => {

        loadBalance();

    }, []);

    return (

        <div className="dashboard">

            {/* NAVBAR */}

            <div className="navbar">

                <h1 className="brand">
                    🏦 Smart Bank
                </h1>

                <button
                    className="logout-btn"
                    onClick={logout}
                >
                    Logout
                </button>

            </div>

            {/* HERO */}

            <div className="hero-card">

                <div>

                    <h1>
                        Welcome Back,
                        {username}
                    </h1>

                    <p>
                        Securely manage your banking.
                    </p>

                </div>

            </div>

            {/* BALANCE */}

            <div className="balance-card">

                <p className="balance-title">
                    Current Balance
                </p>

                <h1 className="balance-amount">
                    ₹ {balance}
                </h1>

            </div>

            {/* ACTION AREA */}

            <div className="dashboard-grid">

                {/* LEFT */}

                <div className="panel">

                    <h2>
                        Banking Actions
                    </h2>

                    <input
                        type="number"
                        placeholder="Enter amount"
                        className="input-field"
                        value={amount}
                        onChange={(e) =>
                            setAmount(
                                e.target.value
                            )
                        }
                    />

                    <button
                        className="primary-btn"
                        onClick={depositMoney}
                    >
                        Deposit Money
                    </button>

                    <button
                        className="withdraw-btn"
                        onClick={withdrawMoney}
                    >
                        Withdraw Money
                    </button>

                    <button
                        className="history-btn"
                        onClick={
                            handleTransactions
                        }
                    >
                        {
                            showTransactions
                            ?
                            "Hide Transactions"
                            :
                            "View Transactions"
                        }
                    </button>

                    {
                        message &&
                        <div className="alert-box">
                            {message}
                        </div>
                    }

                </div>

                {/* RIGHT */}

                <div className="panel">

                    <h2>
                        Transaction History
                    </h2>

                    {
                        showTransactions
                        ?

                        <div className="transaction-box">

                            {
                                transactions
                                ?
                                transactions
                                :
                                "No Transactions"
                            }

                        </div>

                        :

                        <div className="empty-box">

                            Click
                            "View Transactions"

                        </div>
                    }

                </div>

            </div>

        </div>
    );
}

export default Dashboard;