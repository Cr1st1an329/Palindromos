import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String palabraOriginal, palabra;
        int i, j, impares = 0;
        boolean EsPalindromo = true;
        char caracterImpar = 0;
        StringBuilder mitad = new StringBuilder();

        System.out.print("Ingresa una frase: ");
        palabraOriginal = entrada.nextLine();
        palabra = palabraOriginal.toLowerCase().replaceAll("\\s+", "");

        Map<Character, Integer> frecuencias = new HashMap<>();

        for (i = 0; i < palabra.length(); i++) {
            char c = palabra.charAt(i);
            if (frecuencias.containsKey(c)) {
                frecuencias.put(c, frecuencias.get(c) + 1);
            } else {
                frecuencias.put(c, 1);
            }
        }

        for (Map.Entry<Character, Integer> entry : frecuencias.entrySet()) {
            char letra = entry.getKey();
            int cantidad = entry.getValue();

            if (cantidad % 2 != 0) {
                impares++;
                caracterImpar = letra;
            }

            for (j = 0; j < cantidad / 2; j++) {
                mitad.append(letra);
            }
        }

        if (impares > 1) {
            System.out.println("Not Possible");
            EsPalindromo = false;
        }

        if (EsPalindromo) {
            String mitadTexto = mitad.toString();
            StringBuilder resultado = new StringBuilder(mitadTexto);
            if (impares == 1) {
                resultado.append(caracterImpar);
            }
            resultado.append(new StringBuilder(mitadTexto).reverse());
            System.out.println("Palíndromo generado: " + resultado);
        }
    }
}
