package ee.notes.app;

public class NotesApp {

    private final String collection;

    public NotesApp(String collection) {
        this.collection = collection;
    }

    public void run() {
        System.out.println("Welcome to the notes tool!");
        System.out.println("Collection: " + collection);
        System.out.println("Bye!");
    }
}