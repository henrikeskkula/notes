package notes.storage;

import java.io.IOException;
import java.util.List;

/**
 * NotesRepository abstracts persistence.
 * Implementation can be file-based, database-based, etc.
 */
public interface NotesRepository {

    /**
     * Loads notes for the given collection.
     * @param collectionName raw collection argument (e.g., "packing_list")
     * @return list of note texts in stored order (each element is a single-line note)
     */
    List<String> load(String collectionName) throws IOException;

    /**
     * Saves notes for the given collection.
     * @param collectionName raw collection argument
     * @param notes list of note texts to persist
     */
    void save(String collectionName, List<String> notes) throws IOException;
}
