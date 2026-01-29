package Metodo_Shuffle;

public class Carta {
    public static enum Cara{
        As, Dos, Tres, cuatro, Cinco, Seis, Siete, Ocho,
        Nueve, Diez, Joker, Reina, Rey
    };
    public static enum Palo{
        Treboles, Diamantes, Corazones, Espadas
    };
    private final Cara cara;
    private final Palo palo;

    public Carta(Cara cara, Palo palo){
        this.cara=cara;
        this.palo=palo;
    }

    public Cara getCara() {
        return cara;
    }

    public Palo getPalo() {
        return palo;
    }

    public String toString(){
        return String.format("%s de %s", cara, palo);
    }
}
