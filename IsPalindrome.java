public class IsPalindrome {
    public static boolean isPalindrome(String str) {
        if (str.length() <= 1) {
           return true;
        }
        if (str.charAt(0) != str.charAt(str.length() - 1)) {
           return false;
        }
        return isPalindrome(str.substring(1, str.length() - 1));
    }

    public static void main(String[] args) {
        String testStr = "racecar";
        System.out.println("Is \"" + testStr + "\" a palindrome? " + isPalindrome(testStr));
    }
    
}
