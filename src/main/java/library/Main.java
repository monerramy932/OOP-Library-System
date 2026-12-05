
package library;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Library library = new Library();

        int choice;

        do {

            System.out.println("\n===== Library Lending System =====");
            System.out.println("1. Add Item");
            System.out.println("2. Add Member");
            System.out.println("3. Borrow Item");
            System.out.println("4. Return Item");
            System.out.println("5. List Catalog");
            System.out.println("6. Report");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            choice = readInt(scanner);

            if (choice == 1) {
                addItem(scanner, library);

            } else if (choice == 2) {
                addMember(scanner, library);

            } else if (choice == 3) {
                borrowItem(scanner, library);

            } else if (choice == 4) {
                returnItem(scanner, library);

            } else if (choice == 5) {
                library.listCatalog();

            } else if (choice == 6) {
                library.printReport();
            }

        } while (choice != 7);

        System.out.println("Goodbye!");

        scanner.close();
    }

    public static void addItem(Scanner scanner, Library library) {

        System.out.println("\nChoose Item Type:");
        System.out.println("1. Book");
        System.out.println("2. Magazine");
        System.out.println("3. DVD");
        System.out.print("Enter type: ");

        int type = readInt(scanner);

        System.out.print("Enter title: ");
        String title = scanner.nextLine();

        try {

            LibraryItem item = null;

            if (type == 1) {

                System.out.print("Enter author: ");
                String author = scanner.nextLine();

                System.out.print("Enter number of pages: ");
                int pages = readInt(scanner);

                item = new Book(title, author, pages);

            } else if (type == 2) {

                System.out.print("Enter issue number: ");
                int issueNumber = readInt(scanner);

                item = new Magazine(title, issueNumber);

            } else if (type == 3) {

                System.out.print("Enter runtime in minutes: ");
                int runtime = readInt(scanner);

                item = new DVD(title, runtime);

            } else {

                System.out.println("Invalid item type.");
                return;
            }

            library.addItem(item);

            System.out.println("Item added successfully!");
            System.out.println("Generated ID: " + item.getId());

        } catch (IllegalArgumentException e) {

            System.out.println("Could not add item: " + e.getMessage());
        }
    }

    public static int readInt(Scanner scanner) {

        while (!scanner.hasNextInt()) {

            System.out.println("Please enter a valid number.");
            scanner.nextLine();
        }

        int number = scanner.nextInt();
        scanner.nextLine();

        return number;
    }
    public static void addMember(Scanner scanner, Library library) {

        System.out.print("Enter member ID: ");
        String memberId = scanner.nextLine();

        System.out.print("Enter member name: ");
        String name = scanner.nextLine();

        System.out.print("Enter maximum allowed items: ");
        int maxAllowed = readInt(scanner);

        try {
            Member member = new Member(memberId, name, maxAllowed);

            library.addMember(member);

            System.out.println("Member added successfully!");

        } catch (IllegalArgumentException e) {
            System.out.println("Could not add member: " + e.getMessage());
        }
    }
    public static void borrowItem(Scanner scanner, Library library) {
        System.out.print("Enter member ID: ");
        String memberId = scanner.nextLine();

        System.out.print("Enter item ID: ");
        String itemId = scanner.nextLine();

        try {
            library.borrowItem(memberId, itemId);
        } catch (LibraryException e) {
            System.out.println("Borrowing failed: " + e.getMessage());
        }
    }
    public static void returnItem(Scanner scanner, Library library) {
        System.out.print("Enter member ID: ");
        String memberId = scanner.nextLine();

        System.out.print("Enter item ID: ");
        String itemId = scanner.nextLine();

        try {
            library.returnItem(memberId, itemId);
        } catch (LibraryException e) {
            System.out.println("Return failed: " + e.getMessage());
        }
    }
}
