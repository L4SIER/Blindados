package com.sgp.app;

import java.util.Scanner;

import com.sgp.model.Blindado;

public class Main {
    public static void main(String[] args) {
        Blindado p1 = new Blindado("M1 SA", 61.3, 120);
        Blindado p2 = new Blindado("T72B3", 47.2, 125);
        p1.exibirDetalhes();
        p2.exibirDetalhes();
        System.out.println(p1.toString());
    }
}