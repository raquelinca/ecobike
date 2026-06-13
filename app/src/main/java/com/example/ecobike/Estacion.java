package com.example.ecobike;

import java.util.ArrayList;
import java.util.List;

public class Estacion {

    private String nombre;
    private int disponibles;
    private int total;

    public Estacion(String nombre, int disponibles, int total) {
        this.nombre = nombre;
        this.disponibles = disponibles;
        this.total = total;
    }

    public String getNombre()    { return nombre; }
    public int getDisponibles()  { return disponibles; }
    public int getTotal()        { return total; }

    public static List<Estacion> obtener() {
        List<Estacion> lista = new ArrayList<>();
        String[] nombres = {"Cumbayá", "La Carolina", "Valle de los Chillos"};
        for (String n : nombres) {
            lista.add(new Estacion(
                    n,
                    DatosBicicletas.disponiblesEn(n),
                    DatosBicicletas.totalEn(n)
            ));
        }
        return lista;
    }
}
