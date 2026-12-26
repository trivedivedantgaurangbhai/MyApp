# MyApp

A native Android authentication application built with Java, SQLite, and Material Design 3.

## Features
- **User Login:** Email format validation (`Patterns.EMAIL_ADDRESS`) and password verification against SQLite.
- **Sign Up:** New user registration with username, email, 10-digit contact, password confirmation, and duplicate account checks.
- **Forgot Password:** Email verification and password reset flow.
- **Dashboard:** Post-login home screen with quick navigation to product actions, password updates, and logout.
- **Modern UI:** Clean Material 3 interface with custom pill-shaped input fields, `Plus Jakarta Sans` typography, and an adaptive launcher icon.

## Tech Stack
- **Language:** Java
- **UI:** XML, Material Design 3
- **Database:** SQLite (`users` table)

## Planned Improvements
- Refactor database operations into a centralized `DatabaseHelper` (`SQLiteOpenHelper`).
- Add session persistence using `SharedPreferences` and clean back-stack navigation.
- Implement SHA-256 password hashing.
- Build out the Product module from the Dashboard.