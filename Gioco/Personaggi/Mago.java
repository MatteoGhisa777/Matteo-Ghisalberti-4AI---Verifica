package Gioco.Personaggi;

public class Mago extends Personaggio {

    public Mago(String nome, int livello, int puntiVita) {
        super(nome, livello, puntiVita);
    }

    @Override
    public void attacca() {
        System.out.println(nome+" lancia una palla di fuoco");
    }

    @Override
    public void difendi() {
        System.out.println(nome+" crea uno scudo magico");
    }
}