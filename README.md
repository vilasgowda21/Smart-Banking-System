# Smart Banking System

A full-stack banking application built with Java backend and React frontend, featuring user registration, login, deposits, withdrawals, balance checking, and transaction history.

## 📋 Table of Contents

- [Features](#features)
- [Tech Stack](#tech-stack)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Running the Application](#running-the-application)
- [API Endpoints](#api-endpoints)
- [Project Structure](#project-structure)
- [Usage](#usage)
- [Contributing](#contributing)
- [License](#license)

## ✨ Features

- **User Registration**: Create new bank accounts with username and password
- **Secure Login**: Authenticate users before accessing banking features
- **Deposit Money**: Add funds to user accounts
- **Withdraw Money**: Withdraw funds with balance validation
- **Balance Inquiry**: Check current account balance
- **Transaction History**: View all deposit and withdrawal transactions
- **Responsive UI**: Modern, user-friendly interface built with React
- **File-based Storage**: Persistent data storage using text files

## 🛠 Tech Stack

### Backend
- **Java**: Core programming language
- **HttpServer**: Built-in Java HTTP server for REST API
- **File I/O**: Text file-based data persistence

### Frontend
- **React**: UI library for building the user interface
- **Vite**: Fast build tool and development server
- **CSS**: Custom styling for modern UI design

## 📋 Prerequisites

Before running this application, ensure you have the following installed:

- **Java Development Kit (JDK)**: Version 11 or higher
  - Download from [Oracle JDK](https://www.oracle.com/java/technologies/javase-jdk11-downloads.html) or [OpenJDK](https://openjdk.java.net/)
- **Node.js**: Version 18 or higher
  - Download from [nodejs.org](https://nodejs.org/)
- **npm**: Comes with Node.js installation

### Verifying Installation

```bash
# Check Java version
java -version

# Check Node.js version
node -version

# Check npm version
npm -version
```

## 🚀 Installation

1. **Clone the repository** (if not already done):
   ```bash
   git clone <repository-url>
   cd smart-banking-system
   ```

2. **Backend Setup**:
   - No additional dependencies required (uses only Java standard library)
   - Data files will be created automatically in `backend/data/`

3. **Frontend Setup**:
   ```bash
   cd frontend/frontend
   npm install
   cd ../..
   ```

## ▶️ Running the Application

### Backend (Java Server)

1. **Compile the Java files**:
   ```bash
   cd backend/src
   javac -d ../bin controller/*.java database/*.java model/*.java service/*.java utils/*.java Main.java
   cd ../..
   ```

2. **Run the server**:
   ```bash
   cd backend
   java -cp bin Main
   ```

   The server will start on `http://localhost:8080`

### Frontend (React App)

1. **Start the development server**:
   ```bash
   cd frontend/frontend
   npm run dev
   ```

   The frontend will be available at `http://localhost:5173` (default Vite port)

### Accessing the Application

- Open your browser and navigate to `http://localhost:5173`
- The backend API will be automatically called by the frontend

## 📡 API Endpoints

The backend provides the following REST endpoints:

| Method | Endpoint | Description | Request Body |
|--------|----------|-------------|--------------|
| GET | `/test` | Test server connectivity | - |
| POST | `/register` | Register a new user | `username,password` |
| POST | `/login` | Login user | `username,password` |
| POST | `/deposit` | Deposit money | `amount` (double) |
| POST | `/withdraw` | Withdraw money | `amount` (double) |
| GET | `/balance` | Get current balance | - |
| GET | `/transactions` | Get transaction history | - |

### API Response Examples

- **Registration Success**: `"Registration Successful"`
- **Login Success**: `"Login Successful"`
- **Deposit Success**: `"Deposit Successful"`
- **Balance**: `"Current Balance : 1000.0"`
- **Transactions**: `"DEPOSIT : 500.0\nWITHDRAW : 200.0"`

## 📁 Project Structure

```
smart-banking-system/
├── backend/
│   ├── data/
│   │   ├── transactions.txt    # Transaction records
│   │   └── users.txt          # User accounts
│   └── src/
│       ├── Main.java          # Application entry point
│       ├── controller/
│       │   └── BankController.java  # HTTP request handling
│       ├── database/
│       │   └── FileDatabase.java    # File I/O operations
│       ├── model/
│       │   ├── Transaction.java     # Transaction model
│       │   └── User.java           # User model
│       ├── service/
│       │   └── BankService.java    # Business logic
│       └── utils/
│           └── Validation.java     # Input validation
└── frontend/
    └── frontend/
        ├── public/
        ├── src/
        │   ├── App.jsx             # Main React component
        │   ├── main.jsx           # React entry point
        │   ├── components/        # Reusable components
        │   ├── pages/
        │   │   ├── Dashboard.jsx  # User dashboard
        │   │   ├── Login.jsx      # Login page
        │   │   └── Register.jsx   # Registration page
        │   ├── services/
        │   │   └── api.js         # API client functions
        │   └── styles/
        │       └── style.css      # Application styles
        ├── package.json
        ├── vite.config.js
        └── index.html
```

## 💡 Usage

1. **Registration**: Create a new account with a unique username (3+ characters) and password (4+ characters)

2. **Login**: Use your credentials to access the banking dashboard

3. **Dashboard Features**:
   - View current balance
   - Deposit money (enter positive amount)
   - Withdraw money (ensure sufficient balance)
   - View transaction history

4. **Data Persistence**: All user data and transactions are stored in text files in the `backend/data/` directory

## 🔧 Development

### Building for Production

```bash
# Frontend production build
cd frontend/frontend
npm run build
```

### Running Tests

```bash
# Frontend linting
cd frontend/frontend
npm run lint
```

### Backend Development

- Modify Java source files in `backend/src/`
- Recompile after changes: `javac -d ../bin *.java */*.java`
- Restart the server to apply changes

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🆘 Troubleshooting

### Common Issues

1. **Port already in use**: If port 8080 is busy, modify the port in `BankController.java`
2. **CORS errors**: The backend includes CORS headers for frontend communication
3. **File permissions**: Ensure write permissions for `backend/data/` directory
4. **Java compilation errors**: Ensure JDK 11+ is installed and `javac` is in PATH

### Backend Logs

The backend prints server status to console. Check for any exception messages.

### Frontend Console

Open browser developer tools to check for JavaScript errors or network issues.

## 📞 Support

For questions or issues, please open an issue in the repository or contact the development team.

---

**Note**: This is a demonstration project for educational purposes. In production, consider using proper databases, authentication mechanisms, and security measures.