package notes.util;

public class Args {

    public static boolean shouldShowHelp(String[] args) {
        return args.length != 1 || args[0].equals("-h") || args[0].equals("--help");
    }

    public static void printUsage() {
        System.out.println("Usage: java Notes.java [COLLECTION]");
        System.out.println();
        System.out.println("This tool allows users to manage short single-line notes within a collection.");
        System.out.println();
        System.out.println("Options:");
        System.out.println("-h, --help       Show this help message and exit");
        System.out.println("[COLLECTION]     The name of the collection to manage");
    }


    public static String getCollection(String[] args) {
        return args[0];
    }
}