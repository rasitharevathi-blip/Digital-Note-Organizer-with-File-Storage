import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        NoteManager manager = new NoteManager();

        manager.loadFromFile();

        while (true) {
            System.out.println("\n===== DIGITAL NOTE ORGANIZER =====");
            System.out.println("1. Add Note");
            System.out.println("2. View Notes");
            System.out.println("3. Search Note");
            System.out.println("4. Delete Note");
            System.out.println("5. Save Notes");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter content: ");
                    String content = sc.nextLine();

                    manager.addNote(title, content);
                    break;

                case 2:
                    manager.viewNotes();
                    break;

                case 3:
                    System.out.print("Enter keyword to search: ");
                    String keyword = sc.nextLine();
                    manager.searchNote(keyword);
                    break;

                case 4:
                    System.out.print("Enter note number to delete: ");
                    int index = sc.nextInt() - 1;
                    manager.deleteNote(index);
                    break;

                case 5:
                    manager.saveToFile();
                    break;

                case 6:
                    manager.saveToFile();
                    System.out.println("Exiting... Goodbye!");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
