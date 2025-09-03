/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package btvnlec8_string;
public class bai8{

    public static int countWords(String input) {
        input = input.trim();
        if (input.isEmpty()) {
            return 0;
        }
        String[] words = input.split("\\s+");
        return words.length;
    }

    public static void main(String[] args) {
        String sentence = " Java is a powerful language ";
        int wordCount = countWords(sentence);
        System.out.println("The number of words in the string is: " + wordCount);
    }
}

