/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package btvnlec8_string;
import java.util.Scanner;
public class Bai1 {public static void main(String[] args){
   Scanner scanner = new Scanner(System.in);
            System.out.print("Nhap mot cau: ");
            String sentence = scanner.nextLine();
            String[]words= sentence.split(" ");
            StringBuilder reversedSentence = new StringBuilder();
            for(int i=words.length-1;i>=0;i--){
                   reversedSentence.append(words[i]);
                   if(i!=0){
                       reversedSentence.append(" ");
                   }
            }
            System.out.println("Cau khi dao nguoc: "+ reversedSentence.toString());
            
}
    
}
