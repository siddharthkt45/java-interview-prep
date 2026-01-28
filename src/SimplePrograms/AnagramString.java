package SimplePrograms;

import java.util.Arrays;

public class AnagramString {
    public static void main(String[] args) {
        String s1 = "assessing";
        String s2 = "sessioning";
    }

    private boolean isAnagram1(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return false;
        }
        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        return Arrays.equals(arr1, arr2);
    }


}
