package programs.strings;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Reverse characters in a string
 * Input: "Java is a powerful language"
 * Output: "egaugnal lufrewop a si avaJ"
 */
public class ReversStringCharacter {

    public static void main(String[] args) {
        String input = "Java is a powerful language";
        String reversed = reverseStringUsingCollection(input);
        System.out.println("Using Collections Output: " + reversed);
        String reversedChars = reverseCharacters(input);
        System.out.println("Using StringBuilder Output: " + reversedChars);
        String reversedWords = reverseWords(input);
        System.out.println("Using StringBuilder Output: " + reversedWords);
        String reversedWordsStreams = reverseWordsUsingStreams(input);
        System.out.println("Using Java 8 Streams Output: " + reversedWordsStreams);
    }

    //Reverse words and characters in a string
    static String reverseStringUsingCollection(String input) {
        List<Character> words = input.chars().mapToObj(c -> (char) c).collect(Collectors.toList());
        System.out.println("Before Reverse: " + words);
        Collections.reverse(words);
        return words.stream()
                .map(String::valueOf)
                .collect(Collectors.joining());

       // return String.join(" ", words);
    }


    static String reverseCharacters(String input) {
        StringBuilder stringBuilder = new StringBuilder(input);
        return stringBuilder.reverse().toString();
    }

    //Using StringBuilder to reverse the words in the input string
    static String reverseWords(String input) {
        String[] words = input.split("\\s+"); // Split by whitespace
        StringBuilder stringBuilder = new StringBuilder();
        for(int wordIndex = words.length - 1; wordIndex >= 0; wordIndex--){
            stringBuilder.append(words[wordIndex]);
            if(wordIndex != 0) {
                stringBuilder.append(" ");
            }
        }
        return stringBuilder.toString().trim();
    }

    static String reverseWordsUsingStreams(String input) {
        return Arrays.stream(input.split("\\s+"))
                .reduce((word1, word2) -> word2 + " " + word1)
                .orElse("");
    }

    static void usingSwap(String input){
        char[] charArray = input.toCharArray();
        int left = 0, right = charArray.length - 1;

        while (left < right) {
            char temp = charArray[left];
            charArray[left] = charArray[right];
            charArray[right] = temp;
            left++;
            right--;
        }
        System.out.println("Reversed: " + new String(charArray));
    }
}
