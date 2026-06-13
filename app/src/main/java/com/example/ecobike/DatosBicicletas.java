package com.example.ecobike;

import java.util.ArrayList;
import java.util.List;

public class DatosBicicletas {

    public static List<Bicicleta> obtener() {
        List<Bicicleta> lista = new ArrayList<>();

        lista.add(new Bicicleta(1, "Cumbayá", true));
        lista.add(new Bicicleta(2, "Cumbayá", true));
        lista.add(new Bicicleta(3, "Cumbayá", true));
        lista.add(new Bicicleta(4, "Cumbayá", true));
        lista.add(new Bicicleta(5, "Cumbayá", false));
        lista.add(new Bicicleta(6, "Cumbayá", true));
        lista.add(new Bicicleta(7, "Cumbayá", true));

        lista.add(new Bicicleta(8, "La Carolina", true));
        lista.add(new Bicicleta(9, "La Carolina", true));
        lista.add(new Bicicleta(10, "La Carolina", false));
        lista.add(new Bicicleta(11, "La Carolina", true));
        lista.add(new Bicicleta(12, "La Carolina", true));

        lista.add(new Bicicleta(13, "Valle de los Chillos", true));
        lista.add(new Bicicleta(14, "Valle de los Chillos", true));
        lista.add(new Bicicleta(15, "Valle de los Chillos", true));

        return lista;
    }

    public static int totalBicicletas() {
        return obtener().size();
    }

    public static int disponiblesEn(String ubicacion) {
        int contador = 0;
        for (Bicicleta b : obtener()) {
            if (b.getUbicacion().equals(ubicacion) && b.isDisponible()) {
                contador++;
            }
        }
        return contador;
    }

    public static int totalEn(String ubicacion) {
        int contador = 0;
        for (Bicicleta b : obtener()) {
            if (b.getUbicacion().equals(ubicacion)) {
                contador++;
            }
        }
        return contador;
    }
}
