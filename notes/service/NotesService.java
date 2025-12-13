package notes.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
 * NotesService holds notes in memory (List<String>).
 * - No printing here
 * - No file I/O here
 * - Pure business logic so it's easy to test and reuse later with storage.
*/
public class NotesService {

    private final List<String> notes = new ArrayList<>();

    
    //Returns an immutable snapshot of current notes.
    public List<String> getNotes() {
        return Collections.unmodifiableList(new ArrayList<>(notes));
    }

    
    //Adds a note to the end of the list.
    public void addNote(String text) {
        notes.add(text);
    }

    /*
     * Deletes a note by 1-based index (1..n).
     * @return deleted note text
     * @throws IndexOutOfBoundsException if index is invalid
    */
    public String deleteNoteByNumber(int oneBasedNumber) {
        int idx = oneBasedNumber - 1; // convert to 0-based
        return notes.remove(idx);
    }

    /**
     * Replaces all notes (useful later when we load from a file).
     */
    public void setNotes(List<String> loaded) {
        notes.clear();
        if (loaded != null) {
            notes.addAll(loaded);
        }
    }

    /**
     * Current size of notes list.
     */
    public int size() {
        return notes.size();
    }
}
