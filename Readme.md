📘 Student Info Manager (CLI - Core Java)

A simple menu-driven CLI application built using Core Java and Object-Oriented Programming (OOP) principles.
This project allows you to add and view student details directly from the terminal.

It’s a beginner-friendly project to practice Java basics and apply OOP concepts in a real-world scenario.

🚀 Features

➕ Add a new student (Name, Roll Number, Course, Email)

📋 View all students in a tabular format

❌ Exit the program safely

Uses OOP concepts: Encapsulation, Abstraction, Objects

🛠 Technologies Used

Java SE (Core Java)

OOP Principles (Classes, Objects, Encapsulation, Abstraction)

ArrayList → To store student records in memory

Scanner → For user input

📂 Project Structure
StudentInfoManager/
│── Student.java               # Student entity class (Encapsulation)
│── StudentManager.java        # Handles student logic (Abstraction)
│── StudentInfoManagerApp.java # Main CLI app (User interaction)
│── README.md                  # Project documentation

▶️ How to Run

Clone or download the project.

Open the folder in Eclipse / IntelliJ IDEA / VS Code or terminal.

Compile the program:

javac Student.java StudentManager.java StudentInfoManagerApp.java


Run the program:

java StudentInfoManagerApp

📸 Example Output
==== Student Info Manager ====
1. Add Student
2. View Students
3. Exit
   Choose an option: 1

--- Add Student ---
Enter Name: Rahul
Enter Roll Number: 101
Enter Course: B.Tech
Enter Email: rahul@example.com
✅ Student added successfully!

==== Student Info Manager ====
1. Add Student
2. View Students
3. Exit
   Choose an option: 2

--- Student List ---
Name            Roll       Course          Email
---------------------------------------------------------------------
Rahul           101        B.Tech          rahul@example.com

🧑‍🏫 OOP Concepts Applied

Encapsulation

Student details (name, roll, course, email) are declared private.

Accessed using getters to protect data integrity.

Abstraction

StudentManager class hides the internal logic of adding and viewing students.

The main app interacts only with exposed methods.

Objects

Each student is represented as an object of the Student class.

Separation of Concerns

Student → Data representation

StudentManager → Business logic

StudentInfoManagerApp → User interaction (CLI)

📌 Future Enhancements

✏️ Update / Delete student details (Full CRUD)

💾 Save student records permanently in a text file or database

🔍 Search student by roll number or name

✅ Input validation for email & roll numbers

👨‍💻 Author

Saurav Shakya
📧 Email: Souravshakya951@gmail.com
🔗 LinkedIn: https://www.linkedin.com/in/sauravkumardotcom/