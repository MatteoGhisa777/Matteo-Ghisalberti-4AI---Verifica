package Gioco;

import Gioco.Personaggi.*;
import Gioco.Utils.GiocoUtils;
import java.util.ArrayList;

public class GiocoMain {

    public static void main(String[] args) {

        ArrayList<Personaggio> personaggi = new ArrayList<>();

        // creo i personaggi
        personaggi.add(new Guerriero("Danny",  10, 150));
        personaggi.add(new Mago("Jhonny", 7, 90));

        // stampo lo status e le azioni dei personaggi
        for (Personaggio p : personaggi) {
            GiocoUtils.stampaStatus(p);
            p.attacca();
            p.difendi();
            System.out.println();
        }
    }
}