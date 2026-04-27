/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package zajecia5zad13;

/**
 *
 * @author Kacper
 */
public class Zajecia5zad13 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String tekst ="Egzamin";
        int [] kol = { 0,1,4,3,2,6,5};
        System.out.println(poprzestawiaj(tekst, kol));
        
        
        
    }
    public static String poprzestawiaj(String tekst, int [] kol){
   String pom="";        
   for(int i=0;i<kol.length;i++){
       pom=pom+tekst.charAt(kol[i]);
   }     
   
   
        return pom;
    }
}
