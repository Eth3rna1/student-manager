# Student Manager

## About
This is my final project for my CSS301 Java class. It is a student manager made in Java that incorporates a GUI that allows CRUD (create, remove, update, delete) operations on student information.

![GUI](/images/initial-gui.png)

The GUI takes in 4 fields:

* First Name
* Last Name
* Age
* Course

This fields make up a record of a student.

## Things I incorporated
* Made use of Java's `swing` library to create the GUI.
* Took advantage of modularization to isolate code and make integrations easier to manage
* Made use of OOP concepts
* Implemented error handling

## How to run

I made a Windows batch `.cmd` file that automatically compiles and runs the Java code. Though, this only works for Windows.

To run manually you must first compile the source code:

```cmd
javac -d out src/*.java
```

Then you can run the Java bytecode by running:

```cmd
java -cp out Main
```
"# student-manager" 
