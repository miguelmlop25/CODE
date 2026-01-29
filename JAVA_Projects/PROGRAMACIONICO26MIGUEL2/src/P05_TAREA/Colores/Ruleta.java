package P05_TAREA.Colores;

public class Ruleta {
    public int numero;

    public Ruleta(int numero) {
        this.numero = numero;
    }

    public String obtenerColorCasilla(){
        if (numero == 0)
            return "Verde";
        else if (numero < 0 || numero > 36)
            return "Error, el número esta fuera del rango";

        String color = "";
        if (numero>=1 && numero<=10 || numero>=19 && numero<=28){
            if (numero % 2 == 0)
                color = "Negro";
            else
                color = "Rojo";
        } else {
            if (numero % 2 == 0)
                color = "Rojo";
            else
                color = "Negro";
        }
        return color;
    }
}

