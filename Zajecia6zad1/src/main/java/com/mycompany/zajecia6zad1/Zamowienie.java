/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.zajecia6zad1;

import java.util.Scanner;

/**
 *
 * @author kacpe
 */
public class Zamowienie {

    public int ileDanych;
    public pozycja[] pozycje;
    public int maksRozmiar;
    public int indeks;

    public Zamowienie() {

        maksRozmiar = 10;
        this.ileDanych = 0;
        pozycje = new pozycja[maksRozmiar];

    }

    public Zamowienie(int maksRozmiar) {
        this.maksRozmiar = maksRozmiar;
        this.ileDanych = 0;
        pozycje = new pozycja[maksRozmiar];
    }

    public void dodajPozycje(pozycja p) {
        
     for(int i=0;i<ileDanych;i++){
         if((pozycje[i]!=null)&&(pozycje[i].nazwaTowaru.equals(p.nazwaTowaru))){
             pozycje[i].ileSztuk+=p.ileSztuk;
             return;
         }
         
     } 
       pozycje[ileDanych] = p;
               ileDanych++;
        
    }

    public double obliczwartosc() {
        double wartosczamowienia = 0;
        for (int i = 0; i < ileDanych; i++) {
            wartosczamowienia += pozycje[i].obliczwartosc();

        }

        return wartosczamowienia;
    }

    public String toString() {
        String text = "";
        text += "\nZamowienie:\n";
        for (int i = 0; i < ileDanych; i++) {
            text += pozycje[i].toString();
            text += "\n";
        }

        text += "\nRazem: " + this.obliczwartosc() + " zl"  +ileDanych;
        return text;
    }

    public void usunPozycje(int indeks) {
        for (int i = indeks + 1; i < ileDanych; i++) {
            pozycje[i - 1] = pozycje[i];
        }
        ileDanych--;

    }

    public void edytujPozycje(int indeks) {
        Scanner in = new Scanner(System.in);
        String nowaNazwa = in.nextLine();
        int nowaCena = in.nextInt();
        int nowaSztuk = in.nextInt();
        pozycje[indeks].nazwaTowaru = nowaNazwa;
        pozycje[indeks].cena = nowaCena;
        pozycje[indeks].ileSztuk = nowaSztuk;
        pozycje[indeks].obliczwartosc();

    }

}
