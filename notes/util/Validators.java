package notes.util;

/**
 * Validators centralize input validation rules.
 * Keep UI clean and avoid duplicating checks everywhere.
*/
public class Validators {

    private Validators() {}

    public static boolean isMenuChoiceValid(String s) {
        return "1".equals(s) || "2".equals(s) || "3".equals(s) || "4".equals(s);
    }

    public static boolean isNoteTextValid(String s) {
        if (s == null) return false;
        String t = s.trim();
        if (t.isEmpty()) return false;
        return t.length() <= 200; // simple guardrail (can be adjusted)
    }

    /**
     * Accepts:
     * - "0" or "000" as cancel
     * - "001".."999" as a number (leading zeros allowed)
    */
    public static boolean isDeleteInputValid(String s) {
        if (s == null) return false;
        String t = s.trim();
        if (t.equals("0") || t.equals("000")) return true;
        return t.matches("\\d{1,3}");
    }

    /**
     * Parses delete input into an integer.
     * Returns 0 when user cancelled.
    */
    public static int parseDeleteNumberOrZero(String s) {
        String t = s.trim();
        if (t.equals("0") || t.equals("000")) return 0;
        return Integer.parseInt(t); // safe if validated
    }
}
