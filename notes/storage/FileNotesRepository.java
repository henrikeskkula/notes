package notes.storage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class FileNotesRepository implements NotesRepository {

    private final Path baseDir;

    public FileNotesRepository(Path baseDir) {
        this.baseDir = baseDir;
    }

    @Override
    public List<String> load(String collectionName) throws IOException {
        ensureBaseDirExists();
        Path file = getCollectionFile(collectionName);

        if (Files.notExists(file)) {
            Files.createFile(file);
            return new ArrayList<>();
        }

        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);

        List<String> notes = new ArrayList<>();
        for (String line : lines) {
            if (line == null) continue;
            String t = line.trim();
            if (!t.isEmpty()) notes.add(t);
        }
        return notes;
    }

    @Override
    public void save(String collectionName, List<String> notes) throws IOException {
        ensureBaseDirExists();
        Path file = getCollectionFile(collectionName);

        if (Files.notExists(file)) {
            Files.createFile(file);
        }

        Path tmp = baseDir.resolve(file.getFileName().toString() + ".tmp");

        List<String> out = new ArrayList<>();
        if (notes != null) {
            for (String n : notes) {
                if (n == null) continue;
                out.add(n.trim());
            }
        }

        Files.write(tmp, out, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING);

        Files.move(tmp, file, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
    }

    private void ensureBaseDirExists() throws IOException {
        if (Files.notExists(baseDir)) {
            Files.createDirectories(baseDir);
        }
    }

    private Path getCollectionFile(String collectionName) {
        String safe = collectionName.replaceAll("[^a-zA-Z0-9_-]", "_");
        return baseDir.resolve(safe + ".txt");
    }
}
