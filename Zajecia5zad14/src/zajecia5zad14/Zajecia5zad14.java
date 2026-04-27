/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package zajecia5zad14;

import java.util.Scanner;

/**
 *
 * @author Kacper
 */
public class Zajecia5zad14 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String t1 = in.nextLine();
        String t2 = in.nextLine();

        System.out.println(czyAnagram(t1, t2));
    }

    public static boolean czyAnagram(String t1, String t2) {
        int[][] tab1 = new int[26][2];
        int[][] tab2 = new int[26][2];
        for (int i = 0; i < 26; i++) {
            tab1[i][0] = i + 65;
            tab1[i][1] = 0;
            tab2[i][0] = i + 65;
            tab2[i][1] = 0;
        }
        for (int i = 0; i < t1.length(); i++) {
        t1+=Character.toUpperCase(t1.charAt(i));
        }
        if (t1.length() == t2.length()) {
            for (int i = 0; i < t1.length(); i++) {
               int liczba1 = t1.charAt(i);
               for (int j = 0; i < 26; i++) {
                    if (liczba1 == tab1[j][0]) {
                       tab1[j][1]++;
                   }
System.out.println(liczba1);
              }
            }
              //  int liczba2 = t2.charAt(i);
          //      for (int j = 0; i < 26; i++) {
            //        if (liczba2 == tab2[j][0]) {
               //         tab2[j][1]++;
              //      }

             //   }
       //     }
       //     for (int i = 0; i < 26; i++) {
        //        if (tab1[i][1] != tab2[i][1]) {
            //        return false;
              //  }
         //   }

        } else  return false;
        

        return true;
    }
}
