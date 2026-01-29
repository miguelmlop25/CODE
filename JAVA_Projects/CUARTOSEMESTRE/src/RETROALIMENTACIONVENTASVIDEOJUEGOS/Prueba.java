package RETROALIMENTACIONVENTASVIDEOJUEGOS;

import java.util.ArrayList;

public class Prueba {
    public static void main(String[] args) {
        Archivo archivo = new Archivo("ventas_videojuegos.txt");
        ArrayList<VideoJuego> videoJuegos;
        videoJuegos=archivo.leerDeArchivo();

        videoJuegos.stream()
                .forEach(videoJuego -> System.out.println(videoJuego));
    }
}
