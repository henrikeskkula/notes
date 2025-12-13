package notes;

import notes.app.NotesApp;
import notes.storage.FileNotesRepository;
import notes.storage.NotesRepository;
import notes.util.Args;

import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) {
        if (Args.shouldShowHelp(args)) {
            Args.printUsage();
            return;
        }

        String collection = Args.getCollection(args);

        // Store files under ./data folder (relative to project run directory)
        NotesRepository repo = new FileNotesRepository(Paths.get("data"));

        NotesApp app = new NotesApp(collection, repo);
        app.run();
    }
}
