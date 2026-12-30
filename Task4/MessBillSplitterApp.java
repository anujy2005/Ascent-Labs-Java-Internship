package Task4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MessBillSplitterApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MessBillSplitter splitter = new MessBillSplitter();

        System.out.println("=== Mess Bill Splitter ===");
        System.out.println("Rule: every expense is split equally among ALL members.");

        while (true) {
            System.out.println();
            System.out.println("1. Add member");
            System.out.println("2. Add expense");
            System.out.println("3. View members");
            System.out.println("4. View all expenses");
            System.out.println("5. View balances");
            System.out.println("6. Who owes whom (settlement)");
            System.out.println("7. Load sample data");
            System.out.println("8. Exit");
            System.out.print("Choose an option (1-8): ");

            if (!scanner.hasNextLine()) {
                System.out.println();
                System.out.println("Input ended. Goodbye!");
                return;
            }
            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                System.out.print("Member name: ");
                String name = readOrNull(scanner);
                if (name == null) { endInput(); return; }
                if (splitter.addMember(name)) {
                    System.out.println("Member added.");
                } else {
                    System.out.println("Not added: name is empty or already exists.");
                }
            } else if (choice.equals("2")) {
                if (!addExpense(scanner, splitter)) { endInput(); return; }
            } else if (choice.equals("3")) {
                showMembers(splitter);
            } else if (choice.equals("4")) {
                showExpenses(splitter);
            } else if (choice.equals("5")) {
                showBalances(splitter);
            } else if (choice.equals("6")) {
                showSettlement(splitter);
            } else if (choice.equals("7")) {
                loadSample(splitter);
            } else if (choice.equals("8")) {
                System.out.println("Goodbye!");
                return;
            } else {
                System.out.println("Invalid choice. Please type a number from 1 to 8.");
            }
        }
    }

    static String readOrNull(Scanner scanner) {
        return scanner.hasNextLine() ? scanner.nextLine() : null;
    }

    static void endInput() {
        System.out.println();
        System.out.println("Input ended. Goodbye!");
    }

    /** Returns false only if input ended. */
    static boolean addExpense(Scanner scanner, MessBillSplitter splitter) {
        if (splitter.getMembers().isEmpty()) {
            System.out.println("Add at least one member first (option 1).");
            return true;
        }
        System.out.print("Who paid? ");
        String payer = readOrNull(scanner);
        if (payer == null) return false;
        System.out.print("Amount (Rs.): ");
        String amountText = readOrNull(scanner);
        if (amountText == null) return false;
        System.out.print("Description: ");
        String description = readOrNull(scanner);
        if (description == null) return false;

        try {
            long paise = MessBillSplitter.parseAmountToPaise(amountText);
            splitter.addExpense(payer, paise, description);
            System.out.println("Expense recorded: " + MessBillSplitter.formatPaise(paise)
                    + " paid by " + splitter.findMember(payer) + " for " + description.trim());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage() + " Expense NOT recorded.");
        }
        return true;
    }

    static void showMembers(MessBillSplitter splitter) {
        if (splitter.getMembers().isEmpty()) {
            System.out.println("No members yet.");
            return;
        }
        System.out.println("Members (" + splitter.getMembers().size() + "):");
        for (String m : splitter.getMembers()) {
            System.out.println("  - " + m);
        }
    }

    static void showExpenses(MessBillSplitter splitter) {
        ArrayList<Expense> list = splitter.getExpenses();
        if (list.isEmpty()) {
            System.out.println("No expenses recorded yet.");
            return;
        }
        System.out.println(String.format("%-4s %-12s %-12s %s", "No.", "Paid by", "Amount", "Description"));
        int number = 1;
        for (Expense e : list) {
            System.out.println(String.format("%-4d %-12s %-12s %s", number++, e.getPaidBy(),
                    MessBillSplitter.formatPaise(e.getAmountPaise()), e.getDescription()));
        }
        System.out.println("Total spent: " + MessBillSplitter.formatPaise(splitter.getTotalSpentPaise()));
    }

    static void showBalances(MessBillSplitter splitter) {
        if (splitter.getMembers().isEmpty()) {
            System.out.println("No members yet.");
            return;
        }
        HashMap<String, Long> balances = splitter.calculateBalances();
        HashMap<String, Long> shares = splitter.calculateShares();
        ArrayList<String> names = new ArrayList<String>(balances.keySet());
        Collections.sort(names);

        System.out.println("Total spent: " + MessBillSplitter.formatPaise(splitter.getTotalSpentPaise())
                + "  (members: " + names.size() + ")");
        System.out.println(String.format("%-12s %-12s %-12s %s", "Member", "Fair share", "Balance", "Meaning"));
        for (String name : names) {
            long b = balances.get(name);
            String meaning;
            if (b > 0) {
                meaning = "gets back " + MessBillSplitter.formatPaise(b);
            } else if (b < 0) {
                meaning = "owes " + MessBillSplitter.formatPaise(-b);
            } else {
                meaning = "settled";
            }
            System.out.println(String.format("%-12s %-12s %-12s %s", name,
                    MessBillSplitter.formatPaise(shares.get(name)), MessBillSplitter.formatPaise(b), meaning));
        }
    }

    static void showSettlement(MessBillSplitter splitter) {
        if (splitter.getMembers().isEmpty()) {
            System.out.println("No members yet.");
            return;
        }
        if (splitter.getExpenses().isEmpty()) {
            System.out.println("No expenses recorded yet. Nothing to settle.");
            return;
        }
        ArrayList<Transfer> transfers = splitter.calculateSettlements();
        if (transfers.isEmpty()) {
            System.out.println("Everyone is settled. Nobody owes anything.");
            return;
        }
        System.out.println("Settlement (who owes whom):");
        for (Transfer t : transfers) {
            System.out.println("  " + t.getFrom() + " pays " + t.getTo() + " "
                    + MessBillSplitter.formatPaise(t.getAmountPaise()));
        }
    }

    static void loadSample(MessBillSplitter splitter) {
        if (!splitter.getMembers().isEmpty() || !splitter.getExpenses().isEmpty()) {
            System.out.println("Sample data can only be loaded into an empty session.");
            return;
        }
        splitter.addMember("Aman");
        splitter.addMember("Riya");
        splitter.addMember("Karan");
        splitter.addExpense("Aman", 120000, "Groceries");
        splitter.addExpense("Riya", 60000, "Milk and eggs");
        splitter.addExpense("Karan", 30000, "Gas cylinder");
        System.out.println("Sample loaded: 3 members, 3 expenses.");
    }
}

class MessBillSplitter {

    private final ArrayList<String> members = new ArrayList<String>();
    private final ArrayList<Expense> expenses = new ArrayList<Expense>();

    // ---------- members ----------


    public boolean addMember(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        if (findMember(name) != null) {
            return false;
        }
        members.add(name.trim());
        return true;
    }


    public String findMember(String name) {
        if (name == null) {
            return null;
        }
        String wanted = name.trim();
        for (String m : members) {
            if (m.equalsIgnoreCase(wanted)) {
                return m;
            }
        }
        return null;
    }

    public ArrayList<String> getMembers() { return members; }
    public ArrayList<Expense> getExpenses() { return expenses; }

    // ---------- expenses ----------

    public void addExpense(String payer, long amountPaise, String description) {
        String realName = findMember(payer);
        if (realName == null) {
            throw new IllegalArgumentException("'" + payer + "' is not a registered member.");
        }
        if (amountPaise <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Description cannot be empty.");
        }
        expenses.add(new Expense(realName, amountPaise, description.trim()));
    }

    public long getTotalSpentPaise() {
        long total = 0;
        for (Expense e : expenses) {
            total += e.getAmountPaise();
        }
        return total;
    }

    // ---------- money helpers ----------


    public static long parseAmountToPaise(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Amount is missing.");
        }
        String t = text.trim();
        // digits, optionally followed by a dot and 1 or 2 digits
        if (!t.matches("\\d{1,9}(\\.\\d{1,2})?")) {
            throw new IllegalArgumentException(
                    "Invalid amount. Use a positive number with at most 2 decimals, e.g. 250 or 99.50.");
        }
        String[] parts = t.split("\\.");
        long rupees = Long.parseLong(parts[0]);
        long paise = 0;
        if (parts.length == 2) {
            String p = parts[1];
            if (p.length() == 1) {
                p = p + "0"; // "99.5" means 50 paise
            }
            paise = Long.parseLong(p);
        }
        return rupees * 100 + paise;
    }


    public static String formatPaise(long paise) {
        String sign = paise < 0 ? "-" : "";
        long abs = Math.abs(paise);
        long rupees = abs / 100;
        long rest = abs % 100;
        return sign + "Rs. " + rupees + "." + (rest < 10 ? "0" : "") + rest;
    }

    // ---------- balances ----------


    public HashMap<String, Long> calculateBalances() {
        HashMap<String, Long> balances = new HashMap<String, Long>();
        if (members.isEmpty()) {
            return balances;
        }

        // Step 1: how much did each person actually pay?
        HashMap<String, Long> paid = new HashMap<String, Long>();
        for (String m : members) {
            paid.put(m, 0L);
        }
        for (Expense e : expenses) {
            paid.put(e.getPaidBy(), paid.get(e.getPaidBy()) + e.getAmountPaise());
        }

        // Step 2: fair share of everyone (equal split of the total)
        long total = getTotalSpentPaise();
        int n = members.size();
        long baseShare = total / n;
        long leftover = total % n; // these many members get 1 extra paisa

        ArrayList<String> sortedNames = new ArrayList<String>(members);
        Collections.sort(sortedNames);

        // Step 3: balance = paid - share
        for (int i = 0; i < sortedNames.size(); i++) {
            String name = sortedNames.get(i);
            long share = baseShare + (i < leftover ? 1 : 0);
            balances.put(name, paid.get(name) - share);
        }
        return balances;
    }


    public HashMap<String, Long> calculateShares() {
        HashMap<String, Long> shares = new HashMap<String, Long>();
        if (members.isEmpty()) {
            return shares;
        }
        long total = getTotalSpentPaise();
        int n = members.size();
        ArrayList<String> sortedNames = new ArrayList<String>(members);
        Collections.sort(sortedNames);
        for (int i = 0; i < sortedNames.size(); i++) {
            shares.put(sortedNames.get(i), total / n + (i < total % n ? 1 : 0));
        }
        return shares;
    }

    // ---------- settlement ----------

    public ArrayList<Transfer> calculateSettlements() {
        HashMap<String, Long> remaining = calculateBalances();
        ArrayList<Transfer> transfers = new ArrayList<Transfer>();

        while (true) {
            String debtor = findExtreme(remaining, true);
            String creditor = findExtreme(remaining, false);
            if (debtor == null || creditor == null) {
                break; // nobody owes anything any more
            }
            long owes = -remaining.get(debtor);
            long receives = remaining.get(creditor);
            long pay = Math.min(owes, receives);

            transfers.add(new Transfer(debtor, creditor, pay));
            remaining.put(debtor, remaining.get(debtor) + pay);
            remaining.put(creditor, remaining.get(creditor) - pay);
        }
        return transfers;
    }

    private static String findExtreme(HashMap<String, Long> balances, boolean wantDebtor) {
        String best = null;
        long bestValue = 0;
        for (Map.Entry<String, Long> entry : balances.entrySet()) {
            long value = entry.getValue();
            if (wantDebtor && value >= 0) continue;
            if (!wantDebtor && value <= 0) continue;

            boolean better;
            if (best == null) {
                better = true;
            } else if (wantDebtor) {
                better = value < bestValue || (value == bestValue && entry.getKey().compareTo(best) < 0);
            } else {
                better = value > bestValue || (value == bestValue && entry.getKey().compareTo(best) < 0);
            }
            if (better) {
                best = entry.getKey();
                bestValue = value;
            }
        }
        return best;
    }
}

class Expense {
    private final String paidBy;
    private final long amountPaise; // money stored as whole paise: Rs. 10.50 = 1050
    private final String description;

    public Expense(String paidBy, long amountPaise, String description) {
        this.paidBy = paidBy;
        this.amountPaise = amountPaise;
        this.description = description;
    }

    public String getPaidBy() { return paidBy; }
    public long getAmountPaise() { return amountPaise; }
    public String getDescription() { return description; }
}

class Transfer {
    private final String from;
    private final String to;
    private final long amountPaise;

    public Transfer(String from, String to, long amountPaise) {
        this.from = from;
        this.to = to;
        this.amountPaise = amountPaise;
    }

    public String getFrom() { return from; }
    public String getTo() { return to; }
    public long getAmountPaise() { return amountPaise; }
}
