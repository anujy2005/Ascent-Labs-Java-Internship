package Task5;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Locale;


public class ReportCardGenerator {

    public static void main(String[] args) {
        if (args.length > 2) {
            System.out.println("Usage: java Task5.ReportCardGenerator [inputFile] [outputFile]");
            System.exit(1);
        }
        String inputPath = args.length >= 1 ? args[0] : findDefaultInput();
        String outputPath = args.length == 2 ? args[1] : defaultOutputFor(inputPath);

        ArrayList<Student> students = new ArrayList<Student>();
        ArrayList<String> problems = new ArrayList<String>();

        // ----- 1. READ the file -----
        try {
            readStudents(inputPath, students, problems);
        } catch (FileNotFoundException e) {
            System.out.println("ERROR: Input file not found (or cannot be opened): " + inputPath);
            System.out.println("Create the file in the folder you are running from, or give the correct path.");
            System.exit(1);
        } catch (IOException e) {
            System.out.println("ERROR: Could not read the file: " + e.getMessage());
            System.exit(1);
        }

        // ----- 2. BUILD the report text -----
        String report = buildReport(inputPath, students, problems);

        // ----- 3. SHOW it and WRITE it to the output file -----
        System.out.print(report);
        try {
            writeReport(outputPath, report);
            System.out.println();
            System.out.println("Report written to: " + outputPath);
        } catch (IOException e) {
            System.out.println("ERROR: Could not write the report file '" + outputPath + "': " + e.getMessage());
            System.exit(1);
        }
    }


    static String findDefaultInput() {
        if (new File("input.txt").exists()) {
            return "input.txt";
        }
        String inTaskFolder = "Task5" + File.separator + "input.txt";
        if (new File(inTaskFolder).exists()) {
            return inTaskFolder;
        }
        return "input.txt"; // not found: the error message will mention this name
    }


    static String defaultOutputFor(String inputPath) {
        File parent = new File(inputPath).getParentFile();
        return parent == null ? "report.txt" : new File(parent, "report.txt").getPath();
    }

    static void readStudents(String path, ArrayList<Student> students, ArrayList<String> problems)
            throws IOException {
        // try-with-resources closes the file automatically
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(path), StandardCharsets.UTF_8))) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (lineNumber == 1 && line.startsWith("\uFEFF")) {
                    line = line.substring(1); // remove invisible BOM that Notepad may add
                }
                if (line.trim().isEmpty()) {
                    continue; // ignore blank lines
                }
                try {
                    students.add(StudentParser.parseLine(line));
                } catch (InvalidRecordException e) {
                    problems.add("Line " + lineNumber + ": " + e.getMessage() + "  -> [" + line.trim() + "]");
                }
            }
        }
    }

    static String buildReport(String inputPath, ArrayList<Student> students, ArrayList<String> problems) {
        StringBuilder sb = new StringBuilder();
        String nl = System.lineSeparator();

        int nameWidth = 4; // at least the width of the word "Name"
        for (Student s : students) {
            nameWidth = Math.max(nameWidth, s.getName().length());
        }
        String rowFormat = "%-4s %-" + nameWidth + "s %-8s %-14s %-11s %-6s %s" + nl;

        sb.append("==================== REPORT CARD ====================").append(nl);
        sb.append("Input file: ").append(inputPath).append(nl).append(nl);

        if (students.isEmpty()) {
            sb.append("No valid student records were found.").append(nl);
        } else {
            sb.append(String.format(Locale.US, rowFormat, "No.", "Name", "Subjects", "Total", "Percentage", "Grade", "Result"));
            int pass = 0;
            double percentSum = 0;
            Student topper = students.get(0);
            int number = 1;
            for (Student s : students) {
                String total = String.format(Locale.US, "%.2f/%.0f", s.getTotal(), s.getMaxTotal());
                String percent = String.format(Locale.US, "%.2f%%", s.getPercentage());
                sb.append(String.format(Locale.US, rowFormat, String.valueOf(number++), s.getName(),
                        String.valueOf(s.getSubjectCount()), total, percent, s.getGrade(),
                        s.isPass() ? "PASS" : "FAIL"));
                if (s.isPass()) pass++;
                percentSum += s.getPercentage();
                if (s.getPercentage() > topper.getPercentage()) topper = s;
            }
            sb.append(nl);
            sb.append("Students processed : ").append(students.size()).append(nl);
            sb.append("Passed / Failed    : ").append(pass).append(" / ").append(students.size() - pass).append(nl);
            sb.append(String.format(Locale.US, "Class average      : %.2f%%", percentSum / students.size())).append(nl);
            sb.append(String.format(Locale.US, "Topper             : %s (%.2f%%)", topper.getName(), topper.getPercentage())).append(nl);
        }

        sb.append(nl).append("Skipped invalid lines: ").append(problems.size()).append(nl);
        for (String p : problems) {
            sb.append("  ").append(p).append(nl);
        }
        sb.append("=====================================================").append(nl);
        return sb.toString();
    }

    static void writeReport(String path, String text) throws IOException {
        try (PrintWriter writer = new PrintWriter(new OutputStreamWriter(
                new java.io.FileOutputStream(path), StandardCharsets.UTF_8))) {
            writer.print(text);
            if (writer.checkError()) {
                throw new IOException("write failed");
            }
        }
    }
}

class Student {
    public static final double MAX_PER_SUBJECT = 100.0;

    private final String name;
    private final ArrayList<Double> marks;

    public Student(String name, ArrayList<Double> marks) {
        this.name = name;
        this.marks = marks;
    }

    public String getName() { return name; }
    public int getSubjectCount() { return marks.size(); }

    public double getTotal() {
        double total = 0;
        for (double m : marks) {
            total += m;
        }
        return total;
    }

    public double getMaxTotal() {
        return marks.size() * MAX_PER_SUBJECT;
    }

    public double getPercentage() {
        double raw = getTotal() / getMaxTotal() * 100.0;
        return Math.round(raw * 100.0) / 100.0;
    }

    public String getGrade() { return GradeCalculator.gradeFor(getPercentage()); }
    public boolean isPass() { return GradeCalculator.isPass(getPercentage()); }
}

class StudentParser {

    public static Student parseLine(String line) throws InvalidRecordException {
        // -1 keeps empty fields at the end, e.g. "Ravi,80," has an empty last mark
        String[] parts = line.split(",", -1);

        if (parts.length < 2) {
            throw new InvalidRecordException("Expected format Name,Mark1,Mark2,... (at least one mark)");
        }

        String name = parts[0].trim();
        if (name.isEmpty()) {
            throw new InvalidRecordException("Student name is missing");
        }

        ArrayList<Double> marks = new ArrayList<Double>();
        for (int i = 1; i < parts.length; i++) {
            marks.add(parseMark(parts[i].trim(), i));
        }
        return new Student(name, marks);
    }

    static double parseMark(String text, int position) throws InvalidRecordException {
        if (text.isEmpty()) {
            throw new InvalidRecordException("Mark " + position + " is empty");
        }
        // optional minus, digits, optional decimal part
        if (!text.matches("-?\\d+(\\.\\d+)?")) {
            throw new InvalidRecordException("Mark " + position + " ('" + text + "') is not a number");
        }
        double value = Double.parseDouble(text);
        if (value < 0) {
            throw new InvalidRecordException("Mark " + position + " (" + text + ") is negative");
        }
        if (value > Student.MAX_PER_SUBJECT) {
            throw new InvalidRecordException("Mark " + position + " (" + text + ") is greater than 100");
        }
        return value;
    }
}
class GradeCalculator {

    public static final double PASS_PERCENTAGE = 40.0;

    public static String gradeFor(double percentage) {
        if (percentage >= 90) return "A+";
        if (percentage >= 80) return "A";
        if (percentage >= 70) return "B";
        if (percentage >= 60) return "C";
        if (percentage >= PASS_PERCENTAGE) return "D";
        return "F";
    }

    public static boolean isPass(double percentage) {
        return percentage >= PASS_PERCENTAGE;
    }
}


class InvalidRecordException extends Exception {
    public InvalidRecordException(String message) {
        super(message);
    }
}
