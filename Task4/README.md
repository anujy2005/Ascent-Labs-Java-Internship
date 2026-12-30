# Mess Bill Splitter

## About the Project

This is a Java program that helps friends sharing a mess or hostel kitchen to split their expenses. It records who paid, how much and for what, and then shows who owes whom.

## Features

* Add members and record expenses (who paid, amount, description).
* Stores expenses in an `ArrayList` and balances in a `HashMap`.
* Shows each person's fair share and balance.
* Shows a settlement list such as "Karan pays Aman Rs. 400.00".
* Money is stored in whole paise, so the calculation is exact.
* Validation for unknown payers, invalid amounts and empty descriptions.

Assumption: every expense is split equally among all registered members.

## Concepts Used

* `ArrayList` and `HashMap`
* Collections and iteration
* Exception handling and input validation

## How to Run

**VS Code** (Extension Pack for Java installed)

1. Open the repository folder in VS Code.
2. Open `Task4/MessBillSplitterApp.java`.
3. Click the **Run** button above the `main()` method.
4. Type the inputs in the terminal.

**PowerShell** (inside the repository folder)

```powershell
javac -d out Task4\MessBillSplitterApp.java
java -cp out Task4.MessBillSplitterApp
```

## Language and Tool

* Java (written for JDK 8 or newer)
* VS Code / PowerShell


