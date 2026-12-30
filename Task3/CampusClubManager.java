package Task3;

import java.util.ArrayList;
import java.util.Scanner;

public class CampusClubManager {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ClubManager club = new ClubManager();

        System.out.println("=== Campus Club Manager ===");

        while (true) {
            System.out.println();
            System.out.println("1. Add President");
            System.out.println("2. Add Treasurer");
            System.out.println("3. Add Volunteer");
            System.out.println("4. Show member summary");
            System.out.println("5. Show roles, responsibilities and permissions");
            System.out.println("6. Check who can approve an expense");
            System.out.println("7. Load sample members");
            System.out.println("8. Exit");
            System.out.print("Choose an option (1-8): ");

            String choice = readLine(scanner);
            if (choice == null) {
                System.out.println();
                System.out.println("Input ended. Goodbye!");
                return;
            }
            choice = choice.trim();

            try {
                if (choice.equals("1")) {
                    String name = ask(scanner, "Name: ");
                    String dept = ask(scanner, "Department: ");
                    int year = Integer.parseInt(ask(scanner, "Term start year (e.g. 2025): ").trim());
                    club.addMember(new President(name, dept, year));
                    System.out.println("President added.");
                } else if (choice.equals("2")) {
                    String name = ask(scanner, "Name: ");
                    String dept = ask(scanner, "Department: ");
                    double limit = Double.parseDouble(ask(scanner, "Spending limit in Rs.: ").trim());
                    club.addMember(new Treasurer(name, dept, limit));
                    System.out.println("Treasurer added.");
                } else if (choice.equals("3")) {
                    String name = ask(scanner, "Name: ");
                    String dept = ask(scanner, "Department: ");
                    int hours = Integer.parseInt(ask(scanner, "Hours served so far: ").trim());
                    club.addMember(new Volunteer(name, dept, hours));
                    System.out.println("Volunteer added.");
                } else if (choice.equals("4")) {
                    club.printSummary();
                } else if (choice.equals("5")) {
                    club.printRoleDetails();
                } else if (choice.equals("6")) {
                    double amount = Double.parseDouble(ask(scanner, "Expense amount in Rs.: ").trim());
                    if (amount < 0) {
                        System.out.println("Amount cannot be negative.");
                    } else {
                        club.printExpenseApproval(amount);
                    }
                } else if (choice.equals("7")) {
                    club.addMember(new President("Aarav Sharma", "Computer", 2025));
                    club.addMember(new Treasurer("Priya Patil", "Commerce", 5000));
                    club.addMember(new Volunteer("Rohan Mehta", "Mechanical", 12));
                    club.addMember(new Volunteer("Sneha Iyer", "IT", 8));
                    System.out.println("4 sample members added.");
                } else if (choice.equals("8")) {
                    System.out.println("Goodbye!");
                    return;
                } else {
                    System.out.println("Invalid choice. Please type a number from 1 to 8.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: please enter a valid number. Member was NOT added.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage() + " Member was NOT added.");
            } catch (IllegalStateException e) {
                System.out.println();
                System.out.println("Input ended. Goodbye!");
                return;
            }
        }
    }

    static String readLine(Scanner scanner) {
        return scanner.hasNextLine() ? scanner.nextLine() : null;
    }


    static String ask(Scanner scanner, String prompt) {
        System.out.print(prompt);
        String line = readLine(scanner);
        if (line == null) {
            throw new IllegalStateException("input ended");
        }
        return line;
    }
}

abstract class Member {

    private static int nextId = 1; // shared counter, gives every member a unique id

    private int id = 0; // 0 = not assigned yet. ClubManager assigns it when the member is added.
    private String name;
    private String department;

    public Member(String name, String department) {
        setName(name);
        setDepartment(department);
    }

    public int getId() { return id; }


    void assignId() {
        if (id == 0) {
            id = nextId++;
        }
    }
    public String getName() { return name; }
    public String getDepartment() { return department; }

    // Setters validate data so an object can never hold bad values.
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    public void setDepartment(String department) {
        if (department == null || department.trim().isEmpty()) {
            throw new IllegalArgumentException("Department cannot be empty.");
        }
        this.department = department.trim();
    }

    // ----- Each subclass MUST provide these -----
    public abstract String getRole();
    public abstract String getResponsibilities();
    public abstract String getPermissions();
    public abstract String getExtraInfo();
    public abstract boolean canApproveExpense(double amount);
}

class President extends Member {

    private int termYear; // year in which the term started

    public President(String name, String department, int termYear) {
        super(name, department);
        setTermYear(termYear);
    }

    public int getTermYear() { return termYear; }

    public void setTermYear(int termYear) {
        if (termYear < 2000 || termYear > 2100) {
            throw new IllegalArgumentException("Term year must be between 2000 and 2100.");
        }
        this.termYear = termYear;
    }

    @Override public String getRole() { return "President"; }

    @Override public String getResponsibilities() {
        return "Leads the club, plans events, represents the club to the college.";
    }

    @Override public String getPermissions() {
        return "Approve events, approve ANY expense, add/remove members.";
    }

    @Override public String getExtraInfo() { return "Term started: " + termYear; }

    @Override public boolean canApproveExpense(double amount) {
        return true; // president has no spending limit
    }
}

class Treasurer extends Member {

    private double spendingLimit; // maximum amount (in Rs.) the treasurer can approve alone

    public Treasurer(String name, String department, double spendingLimit) {
        super(name, department);
        setSpendingLimit(spendingLimit);
    }

    public double getSpendingLimit() { return spendingLimit; }

    public void setSpendingLimit(double spendingLimit) {
        if (spendingLimit < 0) {
            throw new IllegalArgumentException("Spending limit cannot be negative.");
        }
        this.spendingLimit = spendingLimit;
    }

    @Override public String getRole() { return "Treasurer"; }

    @Override public String getResponsibilities() {
        return "Keeps club accounts, collects fees, tracks all income and expenses.";
    }

    @Override public String getPermissions() {
        return "Manage funds, approve expenses up to Rs. " + String.format("%.2f", spendingLimit) + ".";
    }

    @Override public String getExtraInfo() {
        return "Spending limit: Rs. " + String.format("%.2f", spendingLimit);
    }

    @Override public boolean canApproveExpense(double amount) {
        return amount <= spendingLimit;
    }
}

class Volunteer extends Member {

    private int hoursServed;

    public Volunteer(String name, String department, int hoursServed) {
        super(name, department);
        setHoursServed(hoursServed);
    }

    public int getHoursServed() { return hoursServed; }

    public void setHoursServed(int hoursServed) {
        if (hoursServed < 0) {
            throw new IllegalArgumentException("Hours served cannot be negative.");
        }
        this.hoursServed = hoursServed;
    }

    @Override public String getRole() { return "Volunteer"; }

    @Override public String getResponsibilities() {
        return "Helps set up and run events, supports other members.";
    }

    @Override public String getPermissions() {
        return "Join events and log volunteer hours. Cannot approve expenses.";
    }

    @Override public String getExtraInfo() { return "Hours served: " + hoursServed; }

    @Override public boolean canApproveExpense(double amount) {
        return false;
    }
}
class ClubManager {

    // List of the BASE type: it can hold President, Treasurer and Volunteer objects.
    private final ArrayList<Member> members = new ArrayList<Member>();

    public void addMember(Member member) {
        member.assignId();
        members.add(member);
    }

    public int getMemberCount() {
        return members.size();
    }

    public void printSummary() {
        if (members.isEmpty()) {
            System.out.println("No members yet.");
            return;
        }
        System.out.println("=== Campus Club Members (" + members.size() + ") ===");
        System.out.println(String.format("%-4s %-10s %-16s %-14s %s",
                "ID", "Role", "Name", "Department", "Details"));
        System.out.println("-------------------------------------------------------------------");
        for (Member m : members) {
            // Polymorphism: Java calls the correct getRole()/getExtraInfo() for each object.
            System.out.println(String.format("%-4d %-10s %-16s %-14s %s",
                    m.getId(), m.getRole(), m.getName(), m.getDepartment(), m.getExtraInfo()));
        }
    }

    public void printRoleDetails() {
        if (members.isEmpty()) {
            System.out.println("No members yet.");
            return;
        }
        for (Member m : members) {
            System.out.println(m.getName() + " (" + m.getRole() + ")");
            System.out.println("  Responsibilities: " + m.getResponsibilities());
            System.out.println("  Permissions     : " + m.getPermissions());
        }
    }

    public void printExpenseApproval(double amount) {
        if (members.isEmpty()) {
            System.out.println("No members yet.");
            return;
        }
        System.out.println("Who can approve an expense of Rs. " + String.format("%.2f", amount) + "?");
        for (Member m : members) {
            System.out.println("  " + m.getName() + " (" + m.getRole() + "): "
                    + (m.canApproveExpense(amount) ? "YES" : "NO"));
        }
    }
}
