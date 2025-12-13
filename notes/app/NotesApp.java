package notes.app;

import notes.service.NotesService;
import notes.ui.ConsoleUI;
import notes.ui.MenuPrinter;
import notes.util.Formatter;
import notes.util.Validators;

import java.util.List;

/**
 * NotesApp controls the CLI flow:
 * - prints menu
 * - reads input
 * - calls service
 *
 * IMPORTANT:
 * - No file I/O here yet (comes later via repository).
 */
public class NotesApp {

    private final String collectionRaw;
    private final String collectionPretty;

    private final ConsoleUI ui = new ConsoleUI();
    private final NotesService service = new NotesService();

    public NotesApp(String collection) {
        this.collectionRaw = collection;
        this.collectionPretty = Formatter.prettifyCollection(collection);
    }

    public void run() {
        ui.println("Welcome to the notes tool!");
        ui.println("");
        ui.println("Collection: " + collectionPretty);

        while (true) {
            MenuPrinter.printMenu();
            String choice = ui.readLine();


            if (!Validators.isMenuChoiceValid(choice)) {
                ui.println("Invalid option. Please choose 1–4.");
                continue;
            }


            switch (choice) {
                case "1":
                    showNotes();
                    break;
                case "2":
                    addNote();
                    break;
                case "3":
                    deleteNote();
                    break;
                case "4":
                    ui.println("Bye!");
                    return;
                default:
                    ui.println("Invalid option. Please choose 1–4.");
            }
        }
    }

    private void showNotes() {
        ui.println("");
        ui.println("Notes:");

        List<String> notes = service.getNotes();
        if (notes.isEmpty()) {
            ui.println("(no notes yet)");
            ui.println("---");
            return;
        }

        for (int i = 0; i < notes.size(); i++) {
            int oneBased = i + 1;
            ui.println(Formatter.formatId3(oneBased) + " - " + notes.get(i));
        }
        ui.println("---");
    }

    private void addNote() {
        ui.println("");
        ui.println("Enter the note:");
        ui.print("> ");
        String text = ui.readLine();

        
        if (!Validators.isNoteTextValid(text)) {
            ui.println("Invalid note. Please enter a non-empty single-line note (max 200 chars).");
            ui.println("---");
            return;
        }
        service.addNote(text);

        ui.println("");
        ui.println("\"" + text + "\" added to " + collectionPretty);
        ui.println("---");
    }

    private void deleteNote() {
        ui.println("");
        if (service.size() == 0) {
            ui.println("No notes to delete.");
            ui.println("---");
            return;
        }

        ui.println("Enter the number of the note to remove or 0 to cancel:");

        // Print list for convenience like the spec example
        List<String> notes = service.getNotes();
        for (int i = 0; i < notes.size(); i++) {
            int oneBased = i + 1;
            ui.println(Formatter.formatId3(oneBased) + " - " + notes.get(i));
        }

        ui.print("> ");
        String input = ui.readLine();

        if (!Validators.isDeleteInputValid(input)) {
            ui.println("Invalid input. Enter 0 to cancel or a note number like 001.");
            ui.println("---");
            return;
        }

        int number = Validators.parseDeleteNumberOrZero(input);

        if (number == 0) {
            ui.println("Cancelled.");
            ui.println("---");
            return;
        }

        if (number < 1 || number > service.size()) {
            ui.println("Invalid note number. Choose between 001 and " + Formatter.formatId3(service.size()) + ".");
            ui.println("---");
            return;
        }

        String deleted = service.deleteNoteByNumber(number);

        ui.println("");
        ui.println("\"" + deleted + "\" deleted from " + collectionPretty);
        ui.println("---");
    }
}
