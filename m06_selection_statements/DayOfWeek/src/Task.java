public class Task {
    public static void main(String[] args) {

        int day = 1;

        // ----Do not change below lines. needed for testing---
        day = args.length > 0 ? Integer.parseInt(args[0]) : day;
        //--------------------------------

        String result = switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thursday";
            case 5 -> "Friday";
            case 6 -> "Saturday";
            case 7 -> "Sunday";
            default -> "No such a day";
        };

        System.out.println(result);
    }
}