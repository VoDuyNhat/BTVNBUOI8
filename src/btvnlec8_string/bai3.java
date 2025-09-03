/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package btvnlec8_string;
import java.util.Scanner;
public class bai3 {

    public static String compressString(String input) {
        if (input == null || input.isEmpty()) {
            return "";
        }

        StringBuilder compressed = new StringBuilder();

        int count = 1; 
        for (int i = 1; i < input.length(); i++) {
            if (input.charAt(i) == input.charAt(i - 1)) {
                count++;
            } else {
                compressed.append(input.charAt(i - 1)).append(count);
                count = 1;
            }
        }

       
        compressed.append(input.charAt(input.length() - 1)).append(count);

        return compressed.toString();
    }

    public static void main(String[] args) {
        String input = "AAABBCDDDD";
        String output = compressString(input);
        System.out.println("chuoi da nen:  " + output);
    }
    
}

