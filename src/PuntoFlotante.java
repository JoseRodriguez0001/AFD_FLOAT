import java.util.Scanner;

public class PuntoFlotante {

    public static boolean evaluarDecimal(String cadenaDecimal) {
        int[][] matrizTransiciones = {
                {2, 8, -1, 1},
                {2, 8, -1, -1},
                {2, 3, 4, -1},
                {5, -1, 4, -1},
                {6, -1, -1, 7},
                {5, -1, 4, -1},
                {6, -1, -1, -1},
                {6, -1, -1, -1},
                {5, -1, -1, -1}
        };

        int estadoActual = 0; // estado inicial del AFD

        for (int i = 0; i < cadenaDecimal.length(); i++) {
            char caracterActual = cadenaDecimal.charAt(i);
            int columnaTransicion = -1;

            // determinar la columna de la matriz de transiciones
            if (Character.isDigit(caracterActual)) {
                columnaTransicion = 0;
            } else if (caracterActual == '.') {
                columnaTransicion = 1;
            } else if (caracterActual == 'e' || caracterActual == 'E') {
                columnaTransicion = 2;
            } else if (caracterActual == '+' || caracterActual == '-') {
                columnaTransicion = 3;
            }

            // si el caracter no coincide con ninguna columna → inválido
            if (columnaTransicion == -1) {
                return false;
            }

            // obtenemos el nuevo estado según la matriz del AFD
            int nuevoEstado = matrizTransiciones[estadoActual][columnaTransicion];

            if (nuevoEstado == -1) { // transición inválida
                return false;
            }

            // validación de signos: solo al inicio o después de e/E
            if ((caracterActual == '+' || caracterActual == '-') && estadoActual != 4 && i != 0) {
                return false;
            }

            estadoActual = nuevoEstado; // actualizar estado
        }

        // última verificación: ¿estado de aceptación?
        return estadoActual == 0 || estadoActual == 2 || estadoActual == 3
                || estadoActual == 5 || estadoActual == 6;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String numero;
        char opcion;

        do {
            System.out.print("Ingrese un numero decimal: ");
            numero = scanner.next();

            if (evaluarDecimal(numero)) {
                System.out.println("El numero \"" + numero + "\" es valido.");
            } else {
                System.out.println("El numero \"" + numero + "\" NO es valido.");
            }

            while (true) {
                System.out.print("¿Desea ingresar otro numero? (s/n): ");
                opcion = scanner.next().charAt(0);

                if (opcion == 's' || opcion == 'S' || opcion == 'n' || opcion == 'N') {
                    break; // válido → salimos del while
                }

                System.out.println("Error, simbolo no identificado papito. Intente de nuevo.");
            }

        } while (opcion == 's' || opcion == 'S');

        System.out.println("Programa finalizado. Despegala ");
        scanner.close();
    }
}

