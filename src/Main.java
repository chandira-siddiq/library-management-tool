
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Library library = new Library();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        try (scanner) {
            System.out.println("*********************");
            System.out.println("Welcome to the Library!");
            System.out.println("*********************");

            boolean isRunning = true;
            while (isRunning) {
                printMenu();
                String input = scanner.nextLine().trim();
                int option;
                try {
                    option = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a number.");
                    continue;
                }

                switch (option) {
                    case 1 ->
                        addBook();
                    case 2 ->
                        viewAllBooks();
                    case 3 ->
                        searchBooks();
                    case 4 ->
                        updateBook();
                    case 5 ->
                        deleteBook();
                    case 6 ->
                        listByCategory();
                    case 7 -> {
                        System.out.println("Exiting...");
                        isRunning = false;
                    }
                    default ->
                        System.out.println("Invalid option. Please try again.");
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println("\nPlease select an option:");
        System.out.println("1. Add a book");
        System.out.println("2. View all books");
        System.out.println("3. Search for a book");
        System.out.println("4. Update a book");
        System.out.println("5. Delete a book");
        System.out.println("6. List books in a category");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void addBook() {
        System.out.println("\n--- Add Book ---");
        System.out.print("Title: ");
        String title = scanner.nextLine().trim();
        System.out.print("Author: ");
        String author = scanner.nextLine();
        System.out.print("Publication Year: ");
        int year = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("**************************");
        System.out.println("Select a category:");
        System.out.print("**************************");
        System.out.println("""
        000 - Computer Science & Information: Coding, libraries, and general phenomena.
        100 - Philosophy & Psychology: Ethics, logic, and how the human mind works.
        200 - Religion: Mythology, the Bible, Quran, and world religions.
        300 - Social Sciences: Law, education, economics, and folklore.
        400 - Language: Dictionaries and books on learning a second language.
        500 - Science: Mathematics, physics, astronomy, and biology.
        600 - Technology & Applied Science: Medicine, engineering, cooking, and business.
        700 - Arts & Recreation: Photography, music, sports, and fine arts.
        800 - Literature: Poetry, plays, and classic literary criticism.
        900 - History & Geography: Biographies, travel guides, and world history.
        1000 - Others.
        """);
        System.out.print("Category: ");
        String category;
        while (true) {
            category = scanner.nextLine().trim();
            if (category.matches("000|100|200|300|400|500|600|700|800|900|1000")) {
                switch (category) {
                    case "000" ->
                        category = "Computer Science & Information";
                    case "100" ->
                        category = "Philosophy & Psychology";
                    case "200" ->
                        category = "Religion";
                    case "300" ->
                        category = "Social Sciences";
                    case "400" ->
                        category = "Language";
                    case "500" ->
                        category = "Science";
                    case "600" ->
                        category = "Technology & Applied Science";
                    case "700" ->
                        category = "Arts & Recreation";
                    case "800" ->
                        category = "Literature";
                    case "900" ->
                        category = "History & Geography";
                    default ->
                        category = "Others";
                }
                break;
            } else {
                System.out.print("Invalid category. Please enter a valid category code: ");
            }
        }

        System.out.print("Book Code: ");
        String bookCode = scanner.nextLine().trim().toUpperCase();
        library.addBook(new Book(title, author, year, category, bookCode));
        System.out.println("Book added successfully!");
    }

    private static void viewAllBooks() {
        System.out.println("\n--- All Books ---");
        List<Book> allBooks = library.getAllBooks();
        if (allBooks.isEmpty()) {
            System.out.println("Library is empty.");
        } else {
            allBooks.forEach(System.out::println);
        }
    }

    private static void searchBooks() {
        System.out.println("\n--- Search Books ---");
        System.out.print("Enter search term (title, author, category or code): ");
        String query = scanner.nextLine();
        List<Book> results = library.searchBooks(query);
        if (results.isEmpty()) {
            System.out.println("No books found.");
        } else {
            results.forEach(System.out::println);
        }
    }

    private static void updateBook() {
        System.out.println("\n--- Update Book ---");
        System.out.print("Enter title of book to update: ");
        String oldTitle = scanner.nextLine();

        System.out.print("New Title: ");
        String title = scanner.nextLine();
        System.out.print("New Author: ");
        String author = scanner.nextLine();
        System.out.print("New Publication Year: ");
        int year = Integer.parseInt(scanner.nextLine());
        System.out.print("New Category: ");
        String category = scanner.nextLine();
        System.out.print("New Book Code: ");
        String bookCode = scanner.nextLine();

        if (library.updateBook(oldTitle, new Book(title, author, year, category, bookCode))) {
            System.out.println("Book updated successfully!");
        } else {
            System.out.println("Book with that title not found.");
        }
    }

    private static void deleteBook() {
        System.out.println("\n--- Delete Book ---");
        System.out.print("Enter title of book to delete: ");
        String title = scanner.nextLine();
        if (library.deleteBook(title)) {
            System.out.println("Book deleted successfully!");
        } else {
            System.out.println("Book with that title not found.");
        }
    }

    private static void listByCategory() {
        System.out.println("\n--- List Books by Category ---");
        System.out.println("""
        000 - Computer Science & Information: Coding, libraries, and general phenomena.
        100 - Philosophy & Psychology: Ethics, logic, and how the human mind works.
        200 - Religion: Mythology, the Bible, Quran, and world religions.
        300 - Social Sciences: Law, education, economics, and folklore.
        400 - Language: Dictionaries and books on learning a second language.
        500 - Science: Mathematics, physics, astronomy, and biology.
        600 - Technology & Applied Science: Medicine, engineering, cooking, and business.
        700 - Arts & Recreation: Photography, music, sports, and fine arts.
        800 - Literature: Poetry, plays, and classic literary criticism.
        900 - History & Geography: Biographies, travel guides, and world history.
        1000 - Others.
    """);
    String category;
    System.out.print("Enter category code: ");
    while (true) {
            category = scanner.nextLine().trim();
            if (category.matches("000|100|200|300|400|500|600|700|800|900|1000")) {
                switch (category) {
                    case "000" ->
                        category = "Computer Science & Information";
                    case "100" ->
                        category = "Philosophy & Psychology";
                    case "200" ->
                        category = "Religion";
                    case "300" ->
                        category = "Social Sciences";
                    case "400" ->
                        category = "Language";
                    case "500" ->
                        category = "Science";
                    case "600" ->
                        category = "Technology & Applied Science";
                    case "700" ->
                        category = "Arts & Recreation";
                    case "800" ->
                        category = "Literature";
                    case "900" ->
                        category = "History & Geography";
                    default ->
                        category = "Others";
                }
                break;
            } else {
                System.out.print("Invalid category. Please enter a valid category code: ");
            }
        }
        List<Book> results = library.listBooksByCategory(category);
        if (results.isEmpty()) {
            System.out.println("No books found in this category.");
        } else {
            results.forEach(System.out::println);
        }
    }
}
