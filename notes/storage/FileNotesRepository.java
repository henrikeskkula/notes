package notes.storage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

/**
 * File-based repository:
 * - Each collection is stored as a separate .txt file.
 * - Each line in file = one note (single-line).
 *
 * Example:
 *   packing_list.txt
 *     delorean
 *     flux capacitor
 *     OUTATIME license plate
 */
public class FileNotesRepository implements NotesRepository {

    private final Path baseDir;

    /**
     * @param baseDir directory where collection files are stored (e.g., "data")
     */
    public FileNotesRepository(Path baseDir) {
        this.baseDir = baseDir;
    }

    @Override
    public List<String> load(String collectionName) throws IOException {
        ensureBaseDirExists();

        Path file = getCollectionFile(collectionName);

        // If file doesn't exist, create it and return empty notes
        if (Files.notExists(file)) {
            Files.createFile(file);
            return new ArrayList<>();
        }

        // Read all lines. Each line is a note.
        // Keep as-is but trim end spaces; ignore empty lines safely.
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

        // Write atomically: write to temp then replace.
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
        // Basic filename hardening: allow letters, digits, underscore, dash
        String safe = collectionName.replaceAll("[^a-zA-Z0-9_-]", "_");
        return baseDir.resolve(safe + ".txt");
    }
}
