# Campus Club Manager

## About the Project

This is a Java program that manages the members of a campus club using object-oriented programming. There is a base `Member` class and three roles: President, Treasurer and Volunteer. Each role has different responsibilities and permissions.

## Features

* Add a President, Treasurer or Volunteer.
* Show a clean summary table of all members.
* Show responsibilities and permissions of each role.
* Check who can approve an expense of a given amount (President: any, Treasurer: up to a limit, Volunteer: never).
* Load sample members for a quick demo.
* Validation, so wrong input does not add a member or crash the program.

## Concepts Used

* Classes and objects
* Inheritance (`President`, `Treasurer`, `Volunteer` extend `Member`)
* Polymorphism (same method call, different behaviour for each role)
* Encapsulation (private fields with validating setters)
* `ArrayList`

## How to Run

**VS Code** (Extension Pack for Java installed)

1. Open the repository folder in VS Code.
2. Open `Task3/CampusClubManager.java`.
3. Click the **Run** button above the `main()` method.
4. Type the inputs in the terminal.

**PowerShell** (inside the repository folder)

```powershell
javac -d out Task3\CampusClubManager.java
java -cp out Task3.CampusClubManager
```

## Language and Tool

* Java (written for JDK 8 or newer)
* VS Code / PowerShell


