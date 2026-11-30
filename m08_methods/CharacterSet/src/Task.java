public class Task {
    public static void main(String[] args) {

        System.out.println(getCharacterSet('7', 'P'));
        System.out.println(getCharacterSet("uppercase"));

    }

    public static String getCharacterSet(char start, char end){
        String result = "";
        for (char eachChar = start; eachChar <= end; eachChar++) {
            result += eachChar;
        }
        return result;
    }

    public static String getCharacterSet(String group){
        switch (group) {
            case "uppercase":
                return getCharacterSet('A', 'Z');
            case "lowercase":
                return getCharacterSet('a', 'z');
            case "digit":
                return getCharacterSet('0', '9');
            case "special":
                return getCharacterSet('!', '.');
            default:
                return "";
        }
    }

}