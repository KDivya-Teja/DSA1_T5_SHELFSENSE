import java.util.Scanner;
public class ShelfSense {
    static String[] books = {"Java", "Discrete Mathematics", "Data Structures"};
    static boolean[] issued = new boolean[books.length];
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("ShelfSense: Library Circulation Management System");
        while (true) {
            System.out.println("\n1. View 2. Issue 3. Return 4. Exit 5. Find by title");
            if (!input.hasNextInt()) break;
            int choice = input.nextInt();
            if (choice == 4) break;
            if (choice == 1) {
                viewBooks(0);
            } else if (choice == 2 || choice == 3) {
                System.out.print("Book ID: ");
                if (!input.hasNextInt()) break;
                // CO1: O(1) lookup by book ID
                int index = input.nextInt() - 1;
                if (index < 0 || index >= books.length) {
                    System.out.println("Invalid book ID.");
                } else if (choice == 2 && !issued[index]) {
                    issued[index] = true;
                    System.out.println("Book issued.");
                } else if (choice == 3 && issued[index]) {
                    issued[index] = false;
                    System.out.println("Book returned.");
                } else {
                    System.out.println("Book is already in that state.");
                }
            } else if (choice == 5) {
                input.nextLine();
                System.out.print("Enter part of the title: ");
                if (!input.hasNextLine()) break;
                findBooks(input.nextLine());
            } else {
                System.out.println("Invalid choice.");
            }
        }
        input.close();
    }
    // CO2: RECURSION
    static void viewBooks(int index) {
        if (index == books.length) return;
        printBook(index);
        viewBooks(index + 1);
    }
    // CO3: Arrays and strings
    static void findBooks(String text) {
        String keyword = text.trim().toLowerCase();
        if (keyword.isEmpty()) {
            System.out.println("Enter a title keyword.");
            return;
        }
        boolean found = false;
        //CO4: Linear Search
        for (int i = 0; i < books.length; i++) {
            if (books[i].toLowerCase().contains(keyword)) {
                printBook(i);
                found = true;
            }
        }
        if (!found) System.out.println("No matching books.");
    }
    static void printBook(int index) {
        String status = issued[index] ? "Issued" : "Available";
        System.out.println((index + 1) + ". " + books[index] + " - " + status);
    }
}
