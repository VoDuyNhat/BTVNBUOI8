/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package btvnlec8_string;
import java.util.Scanner;
public class bai2 { public static void main(String[] args){
   Scanner scanner = new Scanner(System.in);
            System.out.println("Nhap ho ten: ");
   String fullname= scanner.nextLine();
   fullname= fullname.trim();
   String[] words= fullname.split("\\s+");
   StringBuilder gg = new StringBuilder();
   for(String word:words){
       if(!word.isEmpty()){
           String dd = word.substring(0,1).toUpperCase()
                   + word.substring(1).toUpperCase();
           gg.append(dd).append(" ");
       }
   }
            System.out.println("Ten sau khi chuyen hoa: "+gg.toString().trim() );
            
 
}
    
}
