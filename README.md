# java-programming-project-based-learning
A simple, practical JavaFX desktop application built to take the hassle out of recording student exam marks, calculating totals and grades, and keeping results organized in one place.
Instead of setting up a heavy database server just to manage a class list, this app keeps everything in a plain text file (exam_results.txt) right inside the project folder. Every time you open the app, your saved student records load right back into the table, and any new entries or deletions are saved automatically.

**How to Compile and Run**

Make sure you have JDK 11 or newer and the JavaFX SDK downloaded on your computer.

Open a terminal inside the ExamResultManagementSystem folder.
Compile Main.java (replace the path with your local JavaFX lib folder): javac --module-path "C:\path\to\javafx-sdk\lib" --add-modules javafx.controls Main.java
Run the application: java --module-path "C:\path\to\javafx-sdk\lib" --add-modules javafx.controls Main

When you add your first student, the app will automatically create exam_results.txt in the same folder using a clean name|roll|mark1|mark2|mark3 format.
