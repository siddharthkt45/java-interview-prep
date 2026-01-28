package SimplePrograms;

public class StringCaseReverse {
    public static void main(String[] args) {
        String s1 = "asEiCNle";
        System.out.println("Reversed case string : " + reverseCase(s1));
    }

    public static String reverseCase(String s1) {
        StringBuilder sb = new StringBuilder();
        for (char s : s1.toCharArray()) {
            if (Character.isUpperCase(s)) {
                sb.append(Character.toLowerCase(s));
            } else {
                sb.append(Character.toUpperCase(s));
            }
        }
        return sb.toString();
    }
}
