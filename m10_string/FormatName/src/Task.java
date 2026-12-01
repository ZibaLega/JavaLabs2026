public class Task {
    public static void main(String[] args) {
        System.out.println(fixFormat("CADEN ARROYO"));
        System.out.println(fixFormat("jaX wOLF"));
    }

    public static String fixFormat(String name) {
        String[] parts = name.trim().split(" ");
        String firstName = parts[0].substring(0, 1).toUpperCase() + parts[0].substring(1).toLowerCase();
        String lastName = parts[1].substring(0, 1).toUpperCase() + parts[1].substring(1).toLowerCase();
        return firstName + " " + lastName;
    }

}