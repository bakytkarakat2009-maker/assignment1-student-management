# Student Management System

## Project Overview
The Student Management System is a Java console application that stores student information and performs basic academic calculations. It demonstrates object-oriented programming, encapsulation, constructors, methods, arrays of objects, loops, and conditional statements.

## Project Structure
```
assignment1-student-management/
├── src/
│   ├── Student.java
│   ├── Course.java
│   └── Main.java
├── docs/
│   └── screenshots/
│       ├── run-output.svg
│       └── main-java-overview.svg
├── README.md
└── .gitignore
```

## Class Descriptions

### Student
The `Student` class represents one student. Its private fields store the student's name, ID, major, GPA, and earned credits. The constructor initializes the name, ID, and major; GPA and credits start at zero. Getters and setters provide controlled access to the data. The class also includes `addCredits()`, `updateGPA()`, `isHonors()`, and `toString()`.

### Course
The `Course` class stores a course name, instructor, and an array of `Student` objects. It demonstrates composition because a course contains student objects. Its methods add students, calculate the average GPA, find the student with the highest number of credits, and display course information.

### Main
The `Main` class creates and updates five students, adds them to a course, and processes the student array using separate static methods:
- `getTopStudent(Student[] arr)`
- `countHonors(Student[] arr)`
- `totalCredits(Student[] arr)`

## Example Results
The program's sample data produces:
- Average GPA: **3.61**
- Total earned credits: **270**
- Honors students (GPA >= 3.5): **3**
- Highest GPA student: **Amina (3.95)**
- Highest-credit student: **Madina (66 credits)**

## Program Screenshots

### Console Output
![Program console output](docs/screenshots/run-output.svg)

### Main Java Class Overview
![Main Java class overview](docs/screenshots/main-java-overview.svg)

## How to Compile and Run
Open a terminal in the project folder and run:

```bash
javac src/*.java
java -cp src Main
```

## Reflection
While developing this project, we practised organizing a Java program into separate classes and using objects to represent real-world information. We learned how constructors initialize objects, how methods perform operations, and how arrays make it possible to process several students.

One important challenge was keeping student data protected while still allowing the program to update it. Encapsulation helped us solve this by making fields private and using getters and setters. The project also helped us understand how classes can work together: the Course class stores Student objects and uses their methods to calculate course information.
