package notes.util;

/**
 * Formatter contains small formatting helpers:
 * - ID formatting: 001, 002 ...
 * - Collection name prettify: packing_list -> Packing List
*/
public class Formatter {

    private Formatter() {}

    public static String formatId3(int oneBasedNumber) {
        return String.format("%03d", oneBasedNumber);
    }

    public static String prettifyCollection(String raw) {
        if (raw == null || raw.isBlank()) return "";
        String[] parts = raw.trim().replace("-", "_").split("_+");
        StringBuilder sb = new StringBuilder();
        for (String p : parts) {
            if (p.isBlank()) continue;
            sb.append(Character.toUpperCase(p.charAt(0)));
            if (p.length() > 1) sb.append(p.substring(1).toLowerCase());
            sb.append(' ');
        }
        return sb.toString().trim();
    }
}
