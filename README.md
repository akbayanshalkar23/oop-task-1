# Object-Oriented Student Management System

## 1. Project Overview

This project is a Student Management System developed using Java. Its purpose is to store student information, manage course enrollment, and perform calculations such as finding the highest GPA, counting honors students, and calculating total credits.

The project demonstrates object-oriented programming concepts, including classes, objects, constructors, encapsulation, arrays, methods, and composition.

## 2. Class Descriptions

### Student Class

The Student class stores information about each student:
- name
- id
- major
- gpa
- credits

It includes a constructor, getters, setters, and methods to add credits, update GPA, check honors status, and display student information using `toString()`.

### Course Class

The Course class stores the course name, instructor, and an array of Student objects.

Its methods allow the program to add students to a course, calculate the average GPA, find the student with the highest number of credits, and display course information.

### Main Class

The Main class runs the program. It creates five Student objects, updates their GPA and credits, creates a Course object, and displays the results.

It also contains three static methods:
- `getTopStudent()` — finds the student with the highest GPA.
- `countHonors()` — counts students with a GPA of 3.5 or higher.
- `totalCredits()` — calculates the total credits of all students.

## 3. How to Compile and Run

Open the `src` folder in the terminal and use these commands:

```bash
javac *.java
java Main
```

## 4. Screenshots

![Program Output](docs/screenshots/output.png)

## 5. Reflection

Through this project, I learned how to create and use Java classes and objects. I practiced constructors, getters, setters, arrays of objects, loops, and methods. I also learned how to use encapsulation to protect data by making fields private and accessing them through methods.

One challenge was understanding how different classes work together, especially how the Course class stores Student objects in an array. This project helped me better understand object-oriented programming and how to organize a Java program into separate classes.