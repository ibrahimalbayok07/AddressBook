import java.util.Scanner;

public class AddressBook {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String[] name = new String[100];
        String[] number = new String[100];
        String[] type = new String[100];
        int count = 0;

        System.out.println("Welcome to our Address Book, please choose what you want");
        while (true) {
            System.out.println(" 1-Add new contact"
                    + "\n 2-Search by name"
                    + "\n 3-Search by number"
                    + "\n 4-Delete contact by name"
                    + "\n 5-Delete contact by number"
                    + "\n 6-Show all contacts"
                    + "\n 7-Exit"
                    + "\n Enter your choice from the list:");

            // Read the whole line and convert it ourselves:
            // typing letters (e.g. "abc") used to crash the program with nextInt().
            String input = s.nextLine().trim();
            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("|<Error in input>| Please enter a number from 1 to 7.");
                continue;
            }

            if (choice == 7) {
                System.out.println("[End the program, Good bye.]");
                break;
            }
            if (choice > 7 || choice < 1) {
                System.out.println("|<Error in input>| Please enter a number from 1 to 7.");
                continue;
            }

            if (choice == 1) {
                if (count >= 100) {
                    System.out.println("Contact list is full!");
                    continue;
                }
                System.out.println("Enter the number:");
                String num = s.nextLine().trim();
                if (num.isEmpty()) {
                    System.out.println("Input failed: the number can't be empty.");
                    continue;
                }
                boolean isExist = false;
                for (int i = 0; i < count; i++) {
                    if (number[i].equals(num)) {
                        isExist = true;
                        break;
                    }
                }
                if (isExist) {
                    System.out.println("Input failed: This number already exists.");
                } else {
                    number[count] = num;

                    System.out.println("Enter the name:");
                    name[count] = s.nextLine().trim(); // keep the name as the user typed it (e.g. "Ahmad")

                    System.out.println("Choose the type (Family, Personal, Work, Other):");
                    String t = s.nextLine().trim();
                    if (t.equalsIgnoreCase("family")) {
                        type[count] = "Family";
                    } else if (t.equalsIgnoreCase("personal")) {
                        type[count] = "Personal";
                    } else if (t.equalsIgnoreCase("work")) {
                        type[count] = "Work";
                    } else {
                        type[count] = "Other";
                        if (!t.equalsIgnoreCase("other")) {
                            System.out.println("Note: Invalid type entered. System set it to 'Other' by default.");
                        }
                    }
                    System.out.println("Name  : " + name[count] + "\nNumber: " + number[count] + "\nType  : " + type[count]);
                    count++;
                    System.out.println("<<< Added Successfully >>>");
                }
            }

            if (choice == 2) {
                boolean flag = false;
                if (count == 0) {
                    System.out.println("The contact list is empty!");
                } else {
                    System.out.println("Enter the name:");
                    String value = s.nextLine().trim().toLowerCase();
                    System.out.println("--- Search Results ---");
                    for (int i = 0; i < count; i++) {
                        // contains(): finds names that include the text anywhere.
                        // Compare in lower case so "ahmad" also finds "Ahmad".
                        if (name[i].toLowerCase().contains(value)) {
                            System.out.println("(" + name[i] + ", " + type[i] + ", " + number[i] + ")");
                            flag = true;
                            // no break: keep searching for other matching names
                        }
                    }
                    if (!flag) {
                        System.out.println("Not found: no name contains \"" + value + "\".");
                    }
                }
            }

            if (choice == 3) {
                boolean flag = false;
                if (count == 0) {
                    System.out.println("The contact list is empty!");
                } else {
                    System.out.println("Enter the number:");
                    String numSearch = s.nextLine().trim();
                    for (int i = 0; i < count; i++) {
                        if (numSearch.equals(number[i])) {
                            System.out.println("Found -> Name: " + name[i] + " | Type: " + type[i]);
                            flag = true;
                        }
                    }
                    if (!flag) {
                        System.out.println("Not found: This number does not exist.");
                    }
                }
            }

            if (choice == 4) {
                if (count == 0) {
                    System.out.println("The contact list is empty!");
                    continue;
                }
                System.out.println("Enter the name of the contact you want to delete:");
                String nameDelete = s.nextLine().trim();
                int deletedCount = 0;
                for (int i = 0; i < count; ) {
                    if (name[i].equalsIgnoreCase(nameDelete)) {
                        // shift every element after i one step to the left, from i to count-2
                        for (int j = i; j < count - 1; j++) {
                            name[j] = name[j + 1];
                            number[j] = number[j + 1];
                            type[j] = type[j + 1];
                        }
                        count--; // one real element less
                        deletedCount++;
                        // don't increase i: a new element has moved into position i
                    } else {
                        i++; // move on only when there was no match
                    }
                }
                if (deletedCount > 0) {
                    System.out.println("<<< Deleted successfully: " + deletedCount + " contact(s) >>>");
                } else {
                    System.out.println("Not found: This name does not exist.");
                }
            }

            if (choice == 5) {
                if (count == 0) {
                    System.out.println("The contact list is empty!");
                    continue;
                }
                System.out.println("Enter the number of the contact you want to delete:");
                String numDelete = s.nextLine().trim();
                int deletedCount = 0; // how many records were deleted
                for (int i = 0; i < count; ) {
                    if (number[i].equals(numDelete)) {
                        for (int j = i; j < count - 1; j++) {
                            name[j] = name[j + 1];
                            number[j] = number[j + 1];
                            type[j] = type[j + 1];
                        }
                        count--;
                        deletedCount++;
                    } else {
                        i++;
                    }
                }
                // The "records deleted" line is printed only when something was really deleted.
                if (deletedCount > 0) {
                    System.out.println("<<< Deleted successfully: " + deletedCount + " contact(s) >>>");
                } else {
                    System.out.println("Not found: This number does not exist.");
                }
            }

            if (choice == 6) {
                if (count == 0) {
                    System.out.println("There are not any contacts.");
                } else {
                    System.out.println("Number of contacts: " + count);
                    for (int i = 0; i < count; i++) {
                        System.out.println("(" + name[i] + ", " + type[i] + ", " + number[i] + ")");
                    }
                }
            }
        }
    }
}
