import java.util.Scanner;

/**
 * Console address book.
 * Contacts are stored in arrays: one row per contact.
 * Each contact can have several phone numbers (numbers[i][0..numberCount[i]-1]).
 */
public class AddressBook {

    static final int MAX_CONTACTS = 100;
    static final int MAX_NUMBERS = 5; // phone numbers per contact

    static String[] name = new String[MAX_CONTACTS];
    static String[] type = new String[MAX_CONTACTS];
    static String[][] numbers = new String[MAX_CONTACTS][MAX_NUMBERS];
    static int[] numberCount = new int[MAX_CONTACTS];
    static int count = 0;

    static Scanner s = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Welcome to our Address Book, please choose what you want");
        while (true) {
            printMenu();

            // Read the whole line and convert it ourselves, so letters don't crash the program.
            int choice;
            try {
                choice = Integer.parseInt(s.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("|<Error in input>| Please enter a number from 1 to 7.");
                continue;
            }

            switch (choice) {
                case 1: addContact(); break;
                case 2: searchByName(); break;
                case 3: searchByNumber(); break;
                case 4: deleteByName(); break;
                case 5: deleteByNumber(); break;
                case 6: showAll(); break;
                case 7:
                    System.out.println("[End the program, Good bye.]");
                    return;
                default:
                    System.out.println("|<Error in input>| Please enter a number from 1 to 7.");
            }
        }
    }

    static void printMenu() {
        System.out.println("\n 1-Add new contact"
                + "\n 2-Search by name"
                + "\n 3-Search by number"
                + "\n 4-Delete contact by name"
                + "\n 5-Delete contact by number"
                + "\n 6-Show all contacts"
                + "\n 7-Exit"
                + "\n Enter your choice from the list:");
    }

    // =====================================================================
    // 1. Add
    // =====================================================================

    /**
     * Bonus: one contact may contain many numbers.
     * If the name already exists, the new number is added to that contact.
     */
    static void addContact() {
        System.out.println("Enter the name:");
        String newName = s.nextLine().trim();
        if (newName.isEmpty()) {
            System.out.println("Input failed: the name can't be empty.");
            return;
        }

        int existing = findExactName(newName);
        if (existing != -1) {
            System.out.println("\"" + name[existing] + "\" already exists. Add a new number to this contact? (y/n)");
            if (s.nextLine().trim().equalsIgnoreCase("y")) {
                addNumbersTo(existing);
            } else {
                System.out.println("Nothing was added.");
            }
            return;
        }

        if (count >= MAX_CONTACTS) {
            System.out.println("Contact list is full!");
            return;
        }

        String num = readNewNumber();
        if (num == null) {
            return; // empty or already stored -> the process is rejected
        }

        name[count] = newName;
        type[count] = readType();
        numbers[count][0] = num;
        numberCount[count] = 1;
        count++;

        int index = count - 1;
        System.out.println("Add another number to " + newName + "? (y/n)");
        if (s.nextLine().trim().equalsIgnoreCase("y")) {
            addNumbersTo(index);
        }
        System.out.println("<<< Added Successfully >>> " + format(index));
    }

    /** Keeps asking for more numbers until the user says no or the contact is full. */
    static void addNumbersTo(int index) {
        while (numberCount[index] < MAX_NUMBERS) {
            String num = readNewNumber();
            if (num != null) {
                numbers[index][numberCount[index]] = num;
                numberCount[index]++;
                System.out.println("<<< Number added to " + name[index] + " >>>");
            }
            if (numberCount[index] == MAX_NUMBERS) {
                System.out.println("This contact reached the maximum of " + MAX_NUMBERS + " numbers.");
                return;
            }
            System.out.println("Add another number? (y/n)");
            if (!s.nextLine().trim().equalsIgnoreCase("y")) {
                return;
            }
        }
    }

    /** Reads a number and checks it is not empty and not stored before. Returns null if rejected. */
    static String readNewNumber() {
        System.out.println("Enter the number:");
        String num = s.nextLine().trim();
        if (num.isEmpty()) {
            System.out.println("Input failed: the number can't be empty.");
            return null;
        }
        // digits only, with an optional + at the start (e.g. +970599123456)
        if (!num.matches("\\+?[0-9]{3,15}")) {
            System.out.println("Input failed: a phone number must contain only digits (3 to 15), optionally starting with +.");
            return null;
        }
        if (findByNumber(num) != -1) {
            System.out.println("Input failed: This number already exists.");
            return null;
        }
        return num;
    }

    static String readType() {
        System.out.println("Choose the type (Family, Personal, Work, Other):");
        String t = s.nextLine().trim();
        if (t.equalsIgnoreCase("family")) return "Family";
        if (t.equalsIgnoreCase("personal")) return "Personal";
        if (t.equalsIgnoreCase("work")) return "Work";
        if (!t.equalsIgnoreCase("other")) {
            System.out.println("Note: Invalid type entered. System set it to 'Other' by default.");
        }
        return "Other";
    }

    // =====================================================================
    // 2. Search by name (contains + Bonus: similar names)
    // =====================================================================

    static void searchByName() {
        if (count == 0) {
            System.out.println("The contact list is empty!");
            return;
        }
        System.out.println("Enter the name:");
        String value = s.nextLine().trim().toLowerCase();
        if (value.isEmpty()) {
            System.out.println("Please type at least one letter.");
            return;
        }

        System.out.println("--- Search Results ---");
        boolean found = false;
        for (int i = 0; i < count; i++) {
            String lower = name[i].toLowerCase();
            if (lower.contains(value)) {
                System.out.println(format(i));
                found = true;
            } else if (isSimilar(lower, value)) {
                System.out.println(format(i) + "   <- similar name");
                found = true;
            }
        }
        if (!found) {
            System.out.println("Not found: no name contains or looks like \"" + value + "\".");
        }
    }

    /**
     * Bonus: "mohamed" should also find "mohamad".
     * Two words are similar when we can turn one into the other with at most
     * 1 change (short words) or 2 changes (words of 6+ letters).
     * Each word of the stored name is compared, so "mohamad ali" matches "mohamed".
     */
    static boolean isSimilar(String storedName, String query) {
        if (query.length() < 3) {
            return false; // too short to be meaningful
        }
        int allowed = query.length() >= 6 ? 2 : 1;
        if (editDistance(storedName, query) <= allowed) {
            return true;
        }
        for (String word : storedName.split("\\s+")) {
            if (editDistance(word, query) <= allowed) {
                return true;
            }
        }
        return false;
    }

    /**
     * Levenshtein distance: the smallest number of single-letter
     * insertions, deletions or replacements to turn a into b.
     * d[i][j] = distance between the first i letters of a and the first j letters of b.
     */
    static int editDistance(String a, String b) {
        int[][] d = new int[a.length() + 1][b.length() + 1];
        for (int i = 0; i <= a.length(); i++) d[i][0] = i;
        for (int j = 0; j <= b.length(); j++) d[0][j] = j;

        for (int i = 1; i <= a.length(); i++) {
            for (int j = 1; j <= b.length(); j++) {
                int cost = a.charAt(i - 1) == b.charAt(j - 1) ? 0 : 1;
                d[i][j] = Math.min(Math.min(
                        d[i - 1][j] + 1,          // delete a letter
                        d[i][j - 1] + 1),         // insert a letter
                        d[i - 1][j - 1] + cost);  // replace (or keep) a letter
            }
        }
        return d[a.length()][b.length()];
    }

    // =====================================================================
    // 3. Search by number
    // =====================================================================

    static void searchByNumber() {
        if (count == 0) {
            System.out.println("The contact list is empty!");
            return;
        }
        System.out.println("Enter the number:");
        int i = findByNumber(s.nextLine().trim());
        if (i == -1) {
            System.out.println("Not found: This number does not exist.");
        } else {
            System.out.println("Found -> " + format(i));
        }
    }

    // =====================================================================
    // 4. Delete by name / 5. Delete by number
    // =====================================================================

    static void deleteByName() {
        if (count == 0) {
            System.out.println("The contact list is empty!");
            return;
        }
        System.out.println("Enter the name of the contact you want to delete:");
        String nameDelete = s.nextLine().trim();
        int deletedCount = 0;
        for (int i = 0; i < count; ) {
            if (name[i].equalsIgnoreCase(nameDelete)) {
                removeContact(i);
                deletedCount++;
                // don't increase i: the next contact has moved into position i
            } else {
                i++;
            }
        }
        if (deletedCount > 0) {
            System.out.println("<<< Deleted successfully: " + deletedCount + " contact(s) >>>");
        } else {
            System.out.println("Not found: This name does not exist.");
        }
    }

    static void deleteByNumber() {
        if (count == 0) {
            System.out.println("The contact list is empty!");
            return;
        }
        System.out.println("Enter the number of the contact you want to delete:");
        String numDelete = s.nextLine().trim();
        int i = findByNumber(numDelete);
        if (i == -1) {
            System.out.println("Not found: This number does not exist.");
            return;
        }

        // If the contact has other numbers, the user may remove only this one.
        if (numberCount[i] > 1) {
            System.out.println(name[i] + " has " + numberCount[i] + " numbers. Delete (n) only this number, or (c) the whole contact?");
            if (s.nextLine().trim().equalsIgnoreCase("n")) {
                removeNumber(i, numDelete);
                System.out.println("<<< Number deleted successfully >>> " + format(i));
                return;
            }
        }
        String deletedName = name[i];
        removeContact(i);
        System.out.println("<<< Deleted successfully: " + deletedName + " >>>");
    }

    /** Shifts every contact after index one place to the left (same idea as my first version). */
    static void removeContact(int index) {
        for (int j = index; j < count - 1; j++) {
            name[j] = name[j + 1];
            type[j] = type[j + 1];
            numbers[j] = numbers[j + 1];
            numberCount[j] = numberCount[j + 1];
        }
        count--;
        // clean the old last row so it doesn't share its numbers array with another row
        name[count] = null;
        type[count] = null;
        numbers[count] = new String[MAX_NUMBERS];
        numberCount[count] = 0;
    }

    static void removeNumber(int index, String num) {
        for (int k = 0; k < numberCount[index]; k++) {
            if (numbers[index][k].equals(num)) {
                for (int m = k; m < numberCount[index] - 1; m++) {
                    numbers[index][m] = numbers[index][m + 1];
                }
                numberCount[index]--;
                numbers[index][numberCount[index]] = null;
                return;
            }
        }
    }

    // =====================================================================
    // 6. Show all + helpers
    // =====================================================================

    static void showAll() {
        if (count == 0) {
            System.out.println("There are not any contacts.");
            return;
        }
        System.out.println("Number of contacts: " + count);
        for (int i = 0; i < count; i++) {
            System.out.println(format(i));
        }
    }

    /** Returns the index of the contact that has this number, or -1. */
    static int findByNumber(String num) {
        for (int i = 0; i < count; i++) {
            for (int k = 0; k < numberCount[i]; k++) {
                if (numbers[i][k].equals(num)) {
                    return i;
                }
            }
        }
        return -1;
    }

    /** Returns the index of the contact with exactly this name (ignoring case), or -1. */
    static int findExactName(String n) {
        for (int i = 0; i < count; i++) {
            if (name[i].equalsIgnoreCase(n)) {
                return i;
            }
        }
        return -1;
    }

    /** (name, type, number1 / number2 / ...) */
    static String format(int i) {
        StringBuilder nums = new StringBuilder();
        for (int k = 0; k < numberCount[i]; k++) {
            if (k > 0) nums.append(" / ");
            nums.append(numbers[i][k]);
        }
        return "(" + name[i] + ", " + type[i] + ", " + nums + ")";
    }
}
