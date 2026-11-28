public class Task {
    public static void main(String[] args) {

        String version = "1.5";

        // ----Do not change below lines. needed for testing---
        version = args.length > 0 ? args[0] : version;
        //--------------------------------

        String name = switch (version) {
            case "1.5" -> "Cupcake";
            case "1.6" -> "Donut";
            case "2.1" -> "Eclair";
            case "2.2" -> "Froyo";
            case "2.3" -> "Gingerbread";
            case "3.1" -> "Honeycomb";
            case "4.0" -> "Ice Cream Sandwich";
            case "4.1" -> "Jelly Bean";
            case "4.4" -> "KitKat";
            case "5.0" -> "Lollipop";
            case "8.0" -> "Oreo";
            case "9.0" -> "Pie";
            default -> "Not a valid version";
        };

        System.out.println(name);
    }
}