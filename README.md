# Student Management System

## 1. Project Overview

The **Student Management System** is a Java console application that stores student information and performs basic academic calculations. The project demonstrates object-oriented programming (OOP), encapsulation, constructors, methods, arrays of objects, loops, and conditional statements.

The program creates five student records, updates their GPA and earned credits, enrolls them in a course, and calculates useful academic statistics.

## 2. Project Objectives

- Create and manage student objects using a separate `Student` class.
- Protect student data with private fields and public getters and setters.
- Store students in an array inside the `Course` class.
- Calculate the average GPA and find the student with the highest number of credits.
- Process an array of students using separate static methods.

## 3. Project Structure

```text
assignment1-student-management/
├── src/
│   ├── Student.java
│   ├── Course.java
│   └── Main.java
├── docs/
│   └── screenshots/
│       ├── run-output.svg
│       ├── main-java-overview.svg
│       └── README.md
├── .gitignore
└── README.md
```

## 4. Class Descriptions

### Student.java

The `Student` class represents one student. It contains these private fields:

- `name` — student's full name.
- `id` — student's identification number.
- `major` — student's study program.
- `gpa` — grade point average.
- `credits` — number of earned credits.

The constructor receives the student's name, ID, and major. GPA and credits are initialized to `0.0` and `0`.

Main methods:

| Method | Purpose |
|---|---|
| Getters and setters | Read or update private student information |
| `addCredits(int amount)` | Adds earned credits |
| `updateGPA(double newGPA)` | Updates GPA (valid range: 0.0–4.0) |
| `isHonors()` | Returns `true` when GPA is at least 3.5 |
| `toString()` | Returns a formatted student record |

### Course.java

The `Course` class stores a course name, instructor, and an array of `Student` objects.

Main methods:

| Method | Purpose |
|---|---|
| `addStudent(Student student, int index)` | Adds a student at the specified array position |
| `courseAverageGPA()` | Calculates the average GPA of enrolled students |
| `highestCreditStudent()` | Finds the enrolled student with the most credits |
| `toString()` | Displays course information and enrollment |

### Main.java

The `Main` class contains the `main()` method. It creates five students, updates their GPAs and credits, enrolls them in the Object-Oriented Programming course, and displays the results.

It also contains the following static array-processing methods:

- `Student getTopStudent(Student[] arr)` — returns the student with the highest GPA.
- `int countHonors(Student[] arr)` — counts students whose GPA is at least 3.5.
- `int totalCredits(Student[] arr)` — calculates the total earned credits.

## 5. Example Program Output

The program produces the following output with the sample data:

```text
=== STUDENT MANAGEMENT SYSTEM ===

--- Student Details ---
Student: Amina | ID: S001 | Major: Computer Science | GPA: 3.95 | Credits: 54
Student: Madina | ID: S002 | Major: Information Technology | GPA: 3.80 | Credits: 66
Student: Alisher | ID: S003 | Major: Software Engineering | GPA: 3.40 | Credits: 50
Student: Dana | ID: S004 | Major: Cybersecurity | GPA: 3.55 | Credits: 48
Student: Dias | ID: S005 | Major: Data Science | GPA: 3.35 | Credits: 52

--- Course Information ---
Course: Object-Oriented Programming | Instructor: Mr. Smith | Enrolled: 5/5
Course Average GPA: 3.61
Highest-Credit Student: Madina (66 credits)

--- Student Array Processing ---
Highest GPA Student: Amina (3.95)
Number of Honors Students: 3
Total Credits Earned: 270
```

## 6. Program Screenshots

The following SVG visual previews are included in the repository. They are illustrative previews, not captured screenshots from an actual IDE or terminal session:

### Console Output
![Program console output](docs/screenshots/run-output.svg)

### Main Java Class Overview
![Main Java class overview](docs/screenshots/main-java-overview.svg)

## 7. How to Compile and Run

Make sure a Java Development Kit (JDK) is installed.

1. Download or clone this repository.
2. Open a terminal in the project folder.
3. Compile the Java source files:

   ```bash
   javac src/*.java
   ```

4. Run the program:

   ```bash
   java -cp src Main
   ```

## 8. Key Concepts Demonstrated

- **Encapsulation:** fields are private and accessed through methods.
- **Constructors:** initialize student and course objects.
- **Arrays of objects:** store and process multiple students.
- **Methods:** separate program operations into reusable functions.
- **Loops:** process students and calculate statistics.
- **Conditional statements:** validate data and identify honors and top students.

## 9. Reflection

While developing this project, we practised organizing a Java program into separate classes and using objects to represent real-world information. We learned how constructors initialize objects, how methods perform operations, and how arrays make it possible to process several students.

One important challenge was protecting student data while still allowing the program to update it. Encapsulation helped us solve this by making fields private and using getters and setters. We also learned how classes can work together: the `Course` class stores `Student` objects and uses their data to calculate course information. Finally, implementing separate static methods helped us practise processing arrays and writing reusable code.
