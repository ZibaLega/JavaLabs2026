public class Task {
    public static void main(String[] args) {

        int monthNum = 1;

        // ----Do not change below lines. needed for testing---
        monthNum = args.length > 0 ? Integer.parseInt(args[0]) : monthNum;
        //--------------------------------

        String monthString = switch (monthNum) {
            case 1 -> "January";
            case 2 -> "February";
            case 3 -> "March";
            case 4 -> "April";
            case 5 -> "May";
            case 6 -> "June";
            case 7 -> "July";
            case 8 -> "August";
            case 9 -> "September";
            case 10 -> "October";
            case 11 -> "November";
            case 12 -> "December";
            default -> "Invalid month";
        };

        System.out.println(monthString);
    }
}