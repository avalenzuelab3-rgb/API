package demo;

import java.util.ArrayList;
import java.util.HashMap;

import ejercicios.paises.ContadorPaises;
import modelo.Usuario;

public class Main {

    public static void main(String[] args) {

        ArrayList<Usuario> usuarios = new ArrayList<>();

        usuarios.add(new Usuario("Carlos", "Guatemala"));
        usuarios.add(new Usuario("Ana", "México"));
        usuarios.add(new Usuario("Pedroo", "Guatemala"));
        usuarios.add(new Usuario("Luis", "España"));
        usuarios.add(new Usuario("María", "México"));
        usuarios.add(new Usuario("José", "Guatemala"));

        HashMap<String, Integer> resultado =
                ContadorPaises.contarPorPais(usuarios);

        System.out.println("Usuarios por país:");

        for (String pais : resultado.keySet()) {
            System.out.println(pais + ": " + resultado.get(pais));
        }
    }
}