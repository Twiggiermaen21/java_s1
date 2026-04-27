/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package zajecia5zad11;

import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zajecia5zad11 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner in = new Scanner (System.in);
   final String str = in.nextLine();
        int start=in.nextInt();
        int ile = in.nextInt();
        System.out.println(strcut(str,start,ile));
       
        
        
    }
   public static String  strcut(String str,int start,int ile){
        String poczatek=str.substring(0,start);
        String koniec= str.substring(start+ile,str.length());
        
       
        return poczatek+koniec;
    }
}
