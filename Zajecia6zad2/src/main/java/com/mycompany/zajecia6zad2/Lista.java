/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.zajecia6zad2;

/**
 *
 * @author kacpe
 */
public class Lista {

    private int[] liczby;
    private int pojemnosc;
    private int rozmiar;
    public int pom;
    public int szukana;

    public Lista(int N) {
        this.liczby = new int[N];
        this.pojemnosc = 10;
        this.rozmiar = 0;

    }

    public void dodajElement(int pom) {
      if(rozmiar>10){
          System.out.println("BŁĄD");
      }else{
        liczby[rozmiar] = pom;
        rozmiar++;
      
      }
    }

    public int znajdz(int szukana) {
        for (int i = 0; i < rozmiar; i++) {
            if (szukana == liczby[i]) {
                return i;
            }

        }

        return 1;
    }

    public void pisz() {
        String text = "";
        text += "\nLista: ";
        text += "\n   Pojemnosc: " + pojemnosc;
        text += "\n   Rozmiar: " + rozmiar;
        text += "\n   Elementy: ";
        for (int i = 0; i < rozmiar; i++) {
            text += liczby[i] + " ";
        }
        text += "\n";
        System.out.println(text);
    }

    public void usunPierwszy() {
for(int i=0;i<liczby.length;i++){
    
}
    }

}
