/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.zajecia6zad1;

/**
 *
 * @author kacpe
 */
public class pozycja {

    public String nazwaTowaru;
    public int ileSztuk;
    public double cena;
    public double rabat;

    public pozycja(String nazwaTowaru, int ileSztuk, double cena) {
        this.nazwaTowaru = nazwaTowaru;
        this.ileSztuk = ileSztuk;
        this.cena = cena;

    }

    public double obliczWartoscZRabatem() {
        this.rabat = 0;
        if (ileSztuk > 5 && ileSztuk <= 10) {
            rabat = cena - cena * 0.05;
        } else if (ileSztuk > 10 && ileSztuk <= 20) {
            rabat = cena - cena * 0.1;
        } else if (ileSztuk > 20) {
            rabat = cena - cena * 0.15;
        }

        return Math.round(rabat);
    }

    public double obliczwartosc() {

        return (ileSztuk * obliczWartoscZRabatem());
    }

    public String toString() {

        return nazwaTowaru + "   " + cena + " zl" + "    " + ileSztuk + " szt." + "    " + obliczwartosc() + " zl." + "   " + "rabat: " + obliczWartoscZRabatem() + "  " + "bez rabatu: " + ileSztuk * cena + " zl.";
    }

}
