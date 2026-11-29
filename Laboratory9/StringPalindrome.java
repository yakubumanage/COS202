/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 9
 * Task 9.4: String Palindrome
 * Description: This program checks whether a sentence
 * is a palindrome while ignoring uppercase letters,
 * spaces and punctuation marks.
 */
package Laboratory9;

public class StringPalindrome {

    public static boolean isPalindrome(String text) {

        String cleaned = text.toLowerCase()
                .replaceAll("[^a-z0-9]", "");

        int left = 0;
        int right = cleaned.length() - 1;

        while (left < right) {

            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {

        String text = "A man, a plan, a canal: Panama";

        System.out.println("Sentence: " + text);

        if (isPalindrome(text)) {

            System.out.println("It is a palindrome.");

        } else {

            System.out.println("It is not a palindrome.");
        }
    }
}