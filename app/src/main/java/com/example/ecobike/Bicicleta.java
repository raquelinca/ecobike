package com.example.ecobike;

public class Bicicleta {
    private int codigo;
    private String ubicacion;
    private boolean disponible;

    public Bicicleta(int codigo, String ubicacion, boolean disponible) {
        this.codigo = codigo;
        this.ubicacion = ubicacion;
        this.disponible = disponible;
    }

    public int getCodigo()        { return codigo; }
    public String getUbicacion()  { return ubicacion; }
    public boolean isDisponible() { return disponible; }
}