
package com.mycompany.zajecia6zad1;

import java.util.Scanner;


public class Zajecia6zad1 {

    public static void main(String[] args) {

        Scanner in1 = new Scanner(System.in);
        pozycja p1 = new pozycja("Chleb", 6, 3.5);
        pozycja p2 = new pozycja("Cukier", 10, 4);
        pozycja p3 = new pozycja("maslo", 15, 10);
        pozycja p4 = new pozycja("maka", 30, 8);
        System.out.println("TOWARY: ");
        System.out.println(p1.toString());
        System.out.println(p2.toString());
        System.out.println(p3.toString());
        System.out.println(p4.toString());
System.out.println("------------------------------------ ");
        Zamowienie z = new Zamowienie(20);

        z.dodajPozycje(p1);
        z.dodajPozycje(p2);
        z.dodajPozycje(p3);
        z.dodajPozycje(p4);
        System.out.println(z);
System.out.println("------------------------------------ ");





       System.out.println("KTORA POZYCJE USUNAC: ");
        int indeks1 = in1.nextInt();
       z.usunPozycje(indeks1);
       System.out.println(z);
        
        System.out.println("KTORA POZYCJE EDYTOWAC: ");
     int indeks2 = in1.nextInt();
     z.edytujPozycje(indeks2);
      System.out.println(z);
   System.out.println("KTORA POZYCJE DODAC: ");
        
             z.dodajPozycje(p4);
        System.out.println(z);
    
    
    }
}
