# Hotel Reservation System

## Project Description
The Hotel Reservation System is a console-based Java application developed as part of the CodeAlpha Java Programming Internship. It allows users to view available rooms, search for room categories, book rooms, view booking details, and cancel reservations.

The project uses Object-Oriented Programming concepts and file handling to manage hotel booking records.

## Features
- View available hotel rooms.
- Search rooms by category.
- Book a room by entering customer details.
- Calculate the total booking amount based on the number of days.
- Simulate payment confirmation.
- View all booking details.
- Cancel existing reservations.
- Store booking records in a text file.
- Load previously saved bookings when the application starts.

## Room Categories

| Room Category | Price per Day |
|---|---:|
| Standard | ₹1,500 |
| Deluxe | ₹2,500 |
| Suite | ₹4,000 |

## Technologies Used
- Java
- Object-Oriented Programming (OOP)
- ArrayList
- Scanner
- File Handling
- FileReader and FileWriter
- BufferedReader and PrintWriter

## How to Run

1. Download or clone this repository.
2. Open the project folder in VS Code.
3. Open the terminal.
4. Compile the Java program:

   `javac HotelReservationSystem.java`

5. Run the application:

   `java HotelReservationSystem`

## Project Structure

```text
CodeAlpha_HotelReservationSystem/
│
├── HotelReservationSystem.java
├── README.md
└── bookings.txt (created when booking records are saved)
```

## Concepts Learned
- Classes and Objects
- Constructors and Methods
- Encapsulation and Object-Oriented Programming
- ArrayList for managing records
- Conditional Statements and Loops
- User Input Handling
- File Reading and Writing
- Basic Reservation Management

## Future Improvements
- Add a graphical user interface.
- Integrate a database for storing customer records.
- Add real payment gateway integration.
- Improve input validation.

## Internship
Developed as part of the CodeAlpha Java Programming Internship.

**Note:** Payment is simulated for demonstration purposes. No actual financial transaction takes place.
