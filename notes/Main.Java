package notes;

import notes.app.NotesApp;
import notes.util.Args;

public class Main {
    public static void main(String[] args) {
        if (Args.shouldShowHelp(args)) {
            Args.printUsage();
            return;
        }

        String collection = Args.getCollection(args);
        NotesApp app = new NotesApp(collection);
        app.run();
    }
}