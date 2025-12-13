package notes.util;

public class Args {

    public static boolean shouldShowHelp(String[] args) {
        return args.length != 1 || args[0].equals("-h") || args[0].equals("--help");
    }

    public static void printUsage() {
        System.out.println("Usage: java Notes.java [COLLECTION]");
    }

    public static String getCollection(String[] args) {
        return args[0];
    }
}