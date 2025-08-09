package Exercise;

import java.util.Scanner;
//abahhhhhhjik
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String word = input.nextLine();
        String answer = longestPalindrome(word);
        System.out.println("En uzun palindrome altstring : " + answer);
    }

    public static String longestPalindrome(String str) {
        String longest = "";
        for (int i = 0; i < str.length(); i++) {
            for (int j = i + 1 ; j <= str.length(); j++) {
                String sub = str.substring(i, j);
                if (checkPalindrome(sub) && sub.length() > longest.length()) {
                    longest = sub;
                }
            }
        }
        return longest;
    }

    public static boolean checkPalindrome(String str) {
        StringBuilder sb = new StringBuilder(str);
        String string = sb.reverse().toString();
        if (str.equals(string)) {
            return true;
        }
        return false;
    }
}
