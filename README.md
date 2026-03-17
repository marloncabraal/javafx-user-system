# JavaFX User System

This is a simple JavaFX desktop application that supports user registration, login, and profile viewing. User data is persisted locally in a CSV file.
Done as COSC 1057 coure project back in 2024.

## Features

- **Register** — Create an account with your name, email, password, and a profile picture
- **Login** — Authenticate with your email and password
- **Profile View** — See your name, email, and profile picture after logging in

## Project Structure

```
javafx-user-system/
├── src/
│   └── main/
│       ├── java/
│       │   ├── module-info.java
│       │   └── application/
│       │       ├── Main.java            # App entry point
│       │       ├── MainStage.java       # Home screen (Login / Register buttons)
│       │       ├── LoginStage.java      # Login screen
│       │       ├── RegisterStage.java   # Registration screen
│       │       ├── ProfileStage.java    # Profile display screen
│       │       └── CSVFunctions.java    # CSV read/write utilities
│       └── resources/
│           └── application/
│               └── application.css      # Application stylesheet
├── pom.xml                              # Maven build file
├── .gitignore
└── README.md
```

## Prerequisites

- **Java 17+** — [Download](https://adoptium.net/)
- **Maven 3.8+** — [Download](https://maven.apache.org/download.cgi)

> JavaFX is managed automatically via Maven — no manual SDK download needed.



## How It Works

- On first launch, a `users.csv` file is automatically created in the project root.
- User credentials and profile picture paths are stored in this CSV file.
- The `users.csv` file is excluded from version control via `.gitignore` to protect user data.

## Notes

- Passwords are stored in **plain text** in the CSV file.
- Profile picture selection stores the **local file path** — the image must exist on the machine running the app.

## License

