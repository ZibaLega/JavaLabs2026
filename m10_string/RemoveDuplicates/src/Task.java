public class Task {
    public static void main(String[] args) {
        System.out.println(uniqueChars("java"));
        System.out.println(uniqueChars("mama"));
    }

    public static String uniqueChars(String str) {

        String unique = "";

        for (int i = 0; i < str.length(); i++) {
            String eachChar = "" + str.charAt(i);
            if (!unique.contains(eachChar)) {
                unique += eachChar;
            }
        }

        return unique;
    }

}