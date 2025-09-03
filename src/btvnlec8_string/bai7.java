/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package btvnlec8_string;
public class bai7 {

    public static String createAcronym(String phrase) {
        String[] words = phrase.split(" ");
        String result = "";

        for (String word : words) {
            if (!word.isEmpty()) {
                result += Character.toUpperCase(word.charAt(0));
            }
        }

        return result;
    }

    public static void main(String[] args) {
        String input = "Object Oriented Programming";
        String acronym = createAcronym(input);
        System.out.println(acronym);
    }
}
