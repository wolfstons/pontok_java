package pontok;

import java.util.Random;

public class Pontok {

    public static void main(String[] args) {

        Pont[] pontok = new Pont[201]; // tömb 0–200-ig

        // tömb feltöltése
        for (int i = 0; i <= 200; i++) {
            pontok[i] = new Pont((int)(Math.random()*10)+1,(int)(Math.random()*15)+1);
        }

        // kiírás
        for (int i = 0; i <= 200; i++) {
            System.out.println(pontok[i].allapot());
            System.out.println("Távolság az origótól: " + pontok[i].tavorigotol());
        }

    }
}