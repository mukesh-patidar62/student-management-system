# Student Management System

## Description
A console-based Java application to manage student records.

## Features
- Add, view, search, update and delete students
- Input validation
- Data saved in `students.txt`, with a background backup

## Technologies Used
Java 17+, Git, GitHub

## Java Concepts Used
- Classes, objects, constructors, `this`, `static`
- Inheritance (`Student extends Person`)
- Abstraction (abstract class `Person`)
- Polymorphism (`details()`)
- Encapsulation (private fields)
- Interface (`Storage`)
- Exception handling
- Collections (`LinkedHashMap`, `ArrayList`)
- File handling and multithreading

## How to Run
```bash
javac -d out src/*.java
java -cp out Main
```

## Sample Output
```text
===== Student Management System =====
1. Add  2. View All  3. Search  4. Update  5. Delete  6. Exit
Choice: 2
ID: 1 | Name: Asha | Age: 22 | Course: MCA | Marks: 85.00
```


## Future Improvements
- MySQL database
- GUI
- Search by name or course

## Author
Mukesh ([mukesh-patidar62](https://github.com/mukesh-patidar62))
