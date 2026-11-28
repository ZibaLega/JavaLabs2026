public class Task {
    public static void main(String[] args) {

        System.out.println("Welcome to Cydeo Apartments!");
        System.out.println("How many bedrooms are you looking for?");

        int numberOfBedrooms = 1;

        // ----Do not change below lines. needed for testing---
        numberOfBedrooms = args.length > 0 ? Integer.parseInt(args[0]) : numberOfBedrooms;
        //--------------------------------

        switch (numberOfBedrooms) {
            case 1 -> {
                System.out.println("One Bedroom Selected");
                System.out.println("Starting Price: 1100");
            }
            case 2 -> {
                System.out.println("Two Bedroom Selected");
                System.out.println("Starting Price: 1850");
            }
            case 3 -> {
                System.out.println("Three Bedroom Selected");
                System.out.println("Starting Price: 2550");
            }
            default -> System.out.println("Sorry, we do not offer that many bedrooms");
        }
    }
}