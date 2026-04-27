/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.ciagfibonaciego;

import java.util.Scanner;

/**
 *
 * @author kacpe
 */
public class CiagFibonaciego {

    public static void main(String[] args) {
        int n = 0;
        CiagFibonaciego fibonacci = new CiagFibonaciego();
        System.out.println(fibonacci.fib(n));

        int elementA = 0; // zmienne pomocnicze symbolizujące
        int elementB = 1; // element poprzedni B i jeszcze wcześniejszy A
        int wynik = 0; // zmienna wynik, pod którą podstawimy obliczoną wartość
        if (n < 2) {
            System.out.println(n);  // jeśli n<2 zwracamy n (dla zera 0 dla jedynki 1)
        }
        for (int i = 2; i <= n; i++) {
            wynik = elementA + elementB; // pod wynik podstawiamy sumę poprzednich elementów
            elementA = elementB; // modyfikujemy zmienne przechowujące
            elementB = wynik;  // dwie ostatnie wartości
        }
        System.out.println(wynik);
    }

    public int fib(int N) {
        if (N == 0) {
            return 0;
        } else if (N == 1) {
            return 1;
        } else {
            return fib(N - 1) + fib(N - 2);
        }
    }

}
