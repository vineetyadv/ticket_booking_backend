# Railway Ticket Booking System

A beginner Java project simulating railway ticket booking via a console menu. Built to practice core OOP concepts using a real-world scenario.

## Features

- Sign up / Log in (BCrypt password hashing)
- Search trains by source and destination
- View and book available seats (2D seat grid)
- View and cancel bookings
- JSON-based persistence across sessions

## Project Structure

```
org.example/
├── App.java                     # Entry point, menu loop
├── entities/
│   ├── User.java                # User with list of tickets
│   ├── Train.java               # Train with stations and seat matrix
│   └── Ticket.java              # Ticket referencing a Train
├── services/
│   ├── UserBookingService.java  # Auth, booking, cancellation logic
│   └── TrainService.java        # Train search and seat updates
└── util/
    └── UserServiceUtil.java     # BCrypt helper
```

## OOP Concepts Used

| Concept | Where |
|---|---|
| **Encapsulation** | Private fields + getters/setters in all entity classes |
| **Composition** | `User` owns `List<Ticket>`; `Ticket` holds a `Train` reference |
| **Abstraction** | Services hide file I/O and JSON logic behind simple method calls |
| **Static members** | `TrainService.trainSelectedForBooking` holds session-level state |
| **Separation of concerns** | Entities (data), Services (logic), Util (helpers), App (I/O) |

## Getting Started

Requires Java 11+ and Gradle.

```bash
git clone https://github.com/your-username/irctc.git
cd irctc
./gradlew run        # or gradlew.bat run on Windows
```

Sign up first (option 1), then log in (option 2) to access all features.

## Tech Stack

Java · Gradle · Jackson (JSON) · jBCrypt · JUnit
