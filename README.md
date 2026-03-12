# Pet Care Scheduler Console Application

![Java](https://img.shields.io/badge/Java-JDK%2025-orange)
![Console App](https://img.shields.io/badge/Application-Console-blue)

---

## Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Functionality](#functionality)
- [Tech Stack](#tech-stack)
- [Setup Instructions](#setup-instructions)
- [Why I Built This](#why-i-built-this)
- [Future Improvements](#future-improvements)
- [License](#license)

---

## Overview

This is a **Java-based console application** for managing pet care schedules.  
Users can register pets, schedule appointments, track upcoming tasks, and maintain a history of past visits.  
Data is persisted to files so it remains available across sessions.

The project demonstrates **object-oriented programming, exception handling, collections, and file I/O**.

---

## Features

- Register pets with unique ID, species/breed, age, and owner information
- Schedule appointments (vet visit, vaccination, grooming)
- Track upcoming and past appointments for each pet
- Generate reports: upcoming appointments in the next week, pets overdue for vet visits
- Input validation and exception handling for invalid data
- Save and load data using Java file I/O

---

## Functionality

- **Register Pet**: Add a new pet profile including registration date.
- **Schedule Appointment**: Set a valid future appointment for an existing pet with optional notes.
- **Display Pets**: List all registered pets.
- **Display Pet Appointments**: Show all appointments for a specific pet.
- **Generate Reports**: Show pets with upcoming appointments and overdue vet visits.
- **Save & Load Data**: Data persists across sessions via serialization.

---

## Tech Stack

- **Java (JDK 21+)**
- Console-based input/output
- Core Java libraries: `java.util`, `java.time`, `java.io`

---

## Setup Instructions

### 1. Clone the repository:

```bash
git clone https://github.com/YourUsername/petcare-scheduler.git
cd petcare-scheduler
```

### 2. Compile the application:
```bash
javac -d classes src/app/*.java
```
### 3. Run the program:
```bash
java -cp classes app.PetCareScheduler
```

## Why I Built This

I built this project to practice object-oriented programming, collections, date/time handling, and file I/O in Java.
It simulates a real-world scenario for managing pets and appointments in a small pet care service.

## Future Improvements

Implement a graphical user interface (GUI)

Use a database for persistent storage

Add notifications for upcoming appointments

Include search functionality by pet name or appointment type

Write unit tests for all functionalities
