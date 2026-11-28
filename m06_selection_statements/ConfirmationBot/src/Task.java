public class Task {
    public static void main(String[] args) {

        char response = 'y';

        // ----Do not change below lines. needed for testing---
        response = args.length > 0 ? args[0].charAt(0) : response;
        //--------------------------------

        String message = switch (response) {
            case 'y' -> "Your request is being processed";
            case 'n' -> "Thank you for your consideration";
            case 'h' -> "Sorry, no live agents are currently available";
            default -> "Invalid entry, please try again";
        };

        System.out.println(message);
    }
}