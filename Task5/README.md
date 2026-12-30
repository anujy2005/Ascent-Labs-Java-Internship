# Report Card Generator

## About the Project

This is a Java program that reads student names and marks from a text file, calculates percentage and grade for each student, and writes the final report into a new file.

## Input Format

Each line of `input.txt` is `Name,Mark1,Mark2,...` and every mark is out of 100. The internship document did not give a format, so this is my assumption. A sample `input.txt` and its output (`sample-output/report.txt`) are included.

## Features

* Reads student data from a text file.
* Calculates total, percentage and grade (A+, A, B, C, D, F; pass at 40%).
* Handles a missing file with a clear error message.
* Handles invalid marks (negative, above 100, empty) and non-numeric values by skipping that line and listing it in the report.
* Writes the final report into a new output file.

## Concepts Used

* File handling (`BufferedReader`, `PrintWriter`)
* Exception handling (including a custom exception)
* Input validation
* `ArrayList` and `String` methods

## How to Run

**VS Code** (Extension Pack for Java installed)

1. Open the repository folder in VS Code.
2. Open `Task5/ReportCardGenerator.java`.
3. Click the **Run** button above the `main()` method.
4. The report is shown in the terminal (no typing needed).
5. `input.txt` is in the `Task5` folder. The program creates `report.txt` in the same folder. To use another file: `java -cp out Task5.ReportCardGenerator myfile.txt my_report.txt`.

**PowerShell** (inside the repository folder)

```powershell
javac -d out Task5\ReportCardGenerator.java
java -cp out Task5.ReportCardGenerator
```

## Language and Tool

* Java (written for JDK 8 or newer)
* VS Code / PowerShell


