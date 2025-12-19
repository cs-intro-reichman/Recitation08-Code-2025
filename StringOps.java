public class StringOps {
    public static void main(String[] args) {
        String testStr = "hello world";
        char testChar = 'o';
        System.out.println("Index of '" + testChar + "' in \"" + testStr + "\": " + indexOf(testStr, testChar));

        String testStr1 = "hell";
        char testChar1 = 't';
        System.out.println("Index of '" + testChar1 + "' in \"" + testStr1 + "\": " + indexOf(testStr1, testChar1));

        String num = "34231";
        System.out.println(stringToInt(num));
    }

    public static boolean stringEquals(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return false;
        }
        if (str1.length() == 0) {
            return true;
        }
        if (str1.charAt(0) != str2.charAt(0)) {
            return false;
        }
        return stringEquals(str1.substring(1), str2.substring(1));
    }

    public static int charRunCount(String str, char ch) {
        if (str.length() == 0) {
            return 0;
        }
        if (str.charAt(0) == ch) {
            return 1 + charRunCount(str.substring(1), ch);
        }
        return charRunCount(str.substring(1), ch);
    }

    public static int hammingDistance(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return -1;
        }
        if (str1.length() == 0) {
            return 0;
        }
        if (str1.charAt(0) != str2.charAt(0)) {
            return 1 + hammingDistance(str1.substring(1), str2.substring(1));
        }
        return hammingDistance(str1.substring(1), str2.substring(1));
    }

    public static boolean isPalindrome(String str) {
        if (str.length() <= 1) {
            return true;
        }
        if (str.charAt(0) != str.charAt(str.length() - 1)) {
            return false;
        }
        return isPalindrome(str.substring(1, str.length() - 1));
    }

    public static int indexOf(String str, char ch) {
        int result = indexOfHelper(str, ch);
        if (result == str.length()) {
            return -1;
        }
        return result;
    }

    private static int indexOfHelper(String str, char ch) {
        if (str.length() == 0) {
            return 0;
        }
        if (str.charAt(0) == ch) {
            return 0;
        }
        return 1 + indexOfHelper(str.substring(1), ch);
    }

    public static int stringToInt(String num) {
        if (num.length() == 0) {
            return 0;
        }
        int digit = num.charAt(0) - '0';
        int numToAdd = (int) (Math.pow(10, num.length() - 1)) * digit;
        return numToAdd + stringToInt(num.substring(1));
    }

    public static boolean isAnagram(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return false;
        }
        if (str1.length() == 0) {
            return true;
        }
        int index = str2.indexOf(str1.charAt(0));
        if (index == -1) {
            return false;
        }
        String temp = str2.substring(0, index);
        if (index != str2.length() - 1) {
            temp += str2.substring(index + 1);
        }
        return isAnagram(str1.substring(1), temp);
    }

    public static boolean isValidParentheses(String s) {
        return isValidParentheses(s, 0);
    }

    private static boolean isValidParentheses(String str, int counter) {
        if (counter < 0) {
            return false;
        }
        if (str.length() == 0) {
            return counter == 0;
        }
        if ("()".indexOf(str.charAt(0)) == -1) {
            return isValidParentheses(str.substring(1), counter);
        }
        return isValidParentheses(str.substring(1), counter + ("))(".indexOf(str.charAt(0)) - 1));
    }
}
