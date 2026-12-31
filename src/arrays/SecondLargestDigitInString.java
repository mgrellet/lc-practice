package arrays;


/**
 * 
 * SecondLargestDigitInString
 * 
 * https://leetcode.com/problems/second-largest-digit-in-a-string/
 * 
 * 
 * 
 * Given an alphanumeric string s, return the second largest numerical digit
 * that appears in s, or -1 if it does not exist.
 * 
 * An alphanumeric string is a string consisting of lowercase English letters
 * and digits.
 * 
 * 
 * 
 * Example 1:
 * 
 * Input: s = "dfa12321afd"
 * Output: 2
 * Explanation: The digits that appear in s are [1, 2, 3]. The second largest
 * digit is 2.
 * Example 2:
 * 
 * Input: s = "abc1111"
 * Output: -1
 * Explanation: The digits that appear in s are [1]. There is no second largest
 * digit.
 * 
 * 
 * Constraints:
 * 
 * 1 <= s.length <= 500
 * s consists of only lowercase English letters and digits.
 * 
 */

public class SecondLargestDigitInString {

    public static void main(String args[]) {
        // System.out.println(secondHighest("dfa12321afd"));
        System.out.println(secondHighest("abc1111"));
        // System.out.println(secondHighest("9a9b3"));
    }

    public static int secondHighest(String s) {

        int max = -1;
        int second = -1;

        int digit = 0;

        for (int i = 0; i < s.toCharArray().length; i++) {

            if (Character.isDigit(s.toCharArray()[i])) {
                digit = Character.getNumericValue(s.toCharArray()[i]);

                if (max < digit) {
                    second = max;
                    max = digit;
                } else if (second < digit && max > digit) {
                    second = digit;
                }
            }
        }

        return second;

    }
}
