/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package btvnlec8_string;
public class bai9 {

    public static String formatNumber(String number) {
        StringBuilder sb = new StringBuilder(number);
        int len = sb.length();

        for (int i = len - 3; i > 0; i -= 3) {
            sb.insert(i, ",");
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        String input = "1234567890";
        String formatted = formatNumber(input);
        System.out.println(formatted);
    }
}

