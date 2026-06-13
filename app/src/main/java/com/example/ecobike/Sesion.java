package com.example.ecobike;

import java.util.HashMap;

public class Sesion {

    private static HashMap<String, String> usuarios = new HashMap<>();

    static {
        usuarios.put("admin", "1234");   // usuario de prueba
    }

    public static void registrar(String usuario, String clave) {
        usuarios.put(usuario, clave);
    }

    public static boolean validar(String usuario, String clave) {
        return usuarios.containsKey(usuario) && usuarios.get(usuario).equals(clave);
    }

    public static boolean existe(String usuario) {
        return usuarios.containsKey(usuario);
    }
}