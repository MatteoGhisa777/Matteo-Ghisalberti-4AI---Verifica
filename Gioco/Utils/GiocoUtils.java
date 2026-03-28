package Gioco.Utils;
import Gioco.Personaggi.Personaggio;

public class GiocoUtils {
    public static void stampaStatus(Personaggio p) {
        System.out.println("-->status del personaggio<--");
        System.out.println("nome: " + p.getNome());
        System.out.println("livello: " + p.getLivello());
        System.out.println("punti-vita: " + p.getPuntiVita());
        System.out.println("\n");
    }
}