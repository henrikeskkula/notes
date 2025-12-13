package notes.app;

import notes.ui.ConsoleUI;
import notes.ui.MenuPrinter;

public class NotesApp {

    private final String collection;
    private final ConsoleUI ui = new ConsoleUI();

    public NotesApp(String collection) {
        this.collection = collection;
    }

    public void run() {
        ui.println("Welcome to the notes tool!");
        ui.println("");
        ui.println("Collection: " + collection);

        while (true) {
            MenuPrinter.printMenu();
            String choice = ui.readLine();

            switch (choice) {
                case "1":
                    ui.println("Show notes (TODO)");
                    break;
                case "2":
                    ui.println("Add note (TODO)");
                    break;
                case "3":
                    ui.println("Delete note (TODO)");
                    break;
                case "4":
                    ui.println("Bye!");
                    return;
                default:
                    ui.println("Invalid option. Please choose 1–4.");
            }
        }
    }
}
