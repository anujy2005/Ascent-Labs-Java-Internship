package Task2;
import java.util.Scanner;
public class TextToolkit {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = null; // no sentence entered yet

        System.out.println("=== Text Toolkit (proposed features) ===");

        while (true) {
            printMenu();
            System.out.print("Choose an option (1-10): ");

            if (!scanner.hasNextLine()) { // input ended
                System.out.println();
                System.out.println("Input ended. Goodbye!");
                return;
            }
            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                System.out.print("Enter a sentence: ");
                if (!scanner.hasNextLine()) {
                    System.out.println();
                    System.out.println("Input ended. Goodbye!");
                    return;
                }
                String input = scanner.nextLine();
                if (input.trim().isEmpty()) {
                    System.out.println("Text cannot be empty. Previous sentence (if any) is kept.");
                } else {
                    text = input;
                    System.out.println("Sentence saved.");
                }
            } else if (choice.equals("10")) {
                System.out.println("Goodbye!");
                return;
            } else if (choice.equals("2") || choice.equals("3") || choice.equals("4")
                    || choice.equals("5") || choice.equals("6") || choice.equals("7")
                    || choice.equals("8") || choice.equals("9")) {
                if (text == null) {
                    System.out.println("Please enter a sentence first (option 1).");
                } else {
                    runOperation(choice, text);
                }
            } else {
                System.out.println("Invalid choice. Please type a number from 1 to 10.");
            }
        }
    }
    static void printMenu() {
        System.out.println();
        System.out.println("1. Enter / change sentence");
        System.out.println("2. Word count");
        System.out.println("3. Character count");
        System.out.println("4. Reverse text");
        System.out.println("5. Vowel and consonant count");
        System.out.println("6. Show all basic results (options 2 to 5)");
        System.out.println("7. Find longest word");
        System.out.println("8. Convert to UPPERCASE");
        System.out.println("9. Convert to lowercase");
        System.out.println("10. Exit");
    }
    static void runOperation(String choice, String text) {
        if (choice.equals("2")) {
            showWordCount(text);
        } else if (choice.equals("3")) {
            showCharacterCount(text);
        } else if (choice.equals("4")) {
            showReverse(text);
        } else if (choice.equals("5")) {
            showVowelConsonant(text);
        } else if (choice.equals("6")) {
            System.out.println("Sentence: " + text);
            showWordCount(text);
            showCharacterCount(text);
            showReverse(text);
            showVowelConsonant(text);
        } else if (choice.equals("7")) {
            showLongestWord(text);
        } else if (choice.equals("8")) {
            System.out.println("Uppercase: " + TextUtils.toUpper(text));
        } else if (choice.equals("9")) {
            System.out.println("Lowercase: " + TextUtils.toLower(text));
        }
    }
    static void showLongestWord(String text) {
        String longest = TextUtils.findLongestWord(text);
        if (longest.isEmpty()) {
            System.out.println("No valid word found.");
        } else {
            System.out.println("Longest word: " + longest);
            System.out.println("Length: " + longest.length());
        }
    }
    static void showWordCount(String text) {
        System.out.println("Word count: " + TextUtils.countWords(text));
    }
    static void showCharacterCount(String text) {
        System.out.println("Characters (with spaces): " + TextUtils.countCharacters(text));
        System.out.println("Characters (without spaces): " + TextUtils.countCharactersWithoutSpaces(text));
    }
    static void showReverse(String text) {
        System.out.println("Reversed: " + TextUtils.reverse(text));
    }
    static void showVowelConsonant(String text) {
        System.out.println("Vowels: " + TextUtils.countVowels(text));
        System.out.println("Consonants: " + TextUtils.countConsonants(text));
    }
}
class TextUtils {
    private static final String VOWELS = "aeiou";
    public static int countWords(String text) {
        String trimmed = text.trim();
        if (trimmed.isEmpty()) {
            return 0;
        }
        // "\\s+" means: one or more whitespace characters
        return trimmed.split("\\s+").length;
    }
    public static int countCharacters(String text) {
        return text.length();
    }
    public static int countCharactersWithoutSpaces(String text) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if (!Character.isWhitespace(text.charAt(i))) {
                count++;
            }
        }
        return count;
    }
    public static String reverse(String text) {
        return new StringBuilder(text).reverse().toString();
    }
    public static int countVowels(String text) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = Character.toLowerCase(text.charAt(i));
            if (VOWELS.indexOf(c) != -1) {
                count++;
            }
        }
        return count;
    }
    public static int countConsonants(String text) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = Character.toLowerCase(text.charAt(i));
            if (Character.isLetter(c) && VOWELS.indexOf(c) == -1) {
                count++;
            }
        }
        return count;
    }
    public static String findLongestWord(String text) {
        String longest = "";
        String trimmed = text.trim();
        if (trimmed.isEmpty()) {
            return longest;
        }
        String[] parts = trimmed.split("\\s+");
        for (String part : parts) {
            String word = stripEdgePunctuation(part);
            if (word.length() > longest.length()) {
                longest = word;
            }
        }
        return longest;
    }
    private static String stripEdgePunctuation(String word) {
        int start = 0;
        int end = word.length();
        while (start < end && !Character.isLetterOrDigit(word.charAt(start))) {
            start++;
        }
        while (end > start && !Character.isLetterOrDigit(word.charAt(end - 1))) {
            end--;
        }
        return word.substring(start, end);
    }
    public static String toUpper(String text) {
        return text.toUpperCase();
    }

    public static String toLower(String text) {
        return text.toLowerCase();
    }
}
