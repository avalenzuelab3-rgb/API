package ejercicios.paises;

import java.util.HashMap;
import java.util.List;

import modelo.Usuario;

public class ContadorPaises {

    public static HashMap<String, Integer> contarPorPais(List<Usuario> usuarios) {

        HashMap<String, Integer> contador = new HashMap<>();

        for (Usuario usuario : usuarios) {

            String pais = usuario.getPais();

            if (contador.containsKey(pais)) {
                contador.put(pais, contador.get(pais) + 1);
            } else {
                contador.put(pais, 1);
            }
        }

        return contador;
    }
}