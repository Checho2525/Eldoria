package util;

import java.util.Scanner;

public class LectorConsola {

    private static final Scanner SCANNER = new Scanner(System.in);

    public static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);

            if (SCANNER.hasNextInt()) {
                int numero = SCANNER.nextInt();
                SCANNER.nextLine();
                return numero;
            }

            System.out.println("Error: introduce un número entero válido.");
            SCANNER.nextLine();
        }
    }

    public static double leerDecimal(String mensaje) {
        while (true) {
            System.out.print(mensaje);

            if (SCANNER.hasNextDouble()) {
                double numero = SCANNER.nextDouble();
                SCANNER.nextLine();
                return numero;
            }

            System.out.println("Error: introduce un número decimal válido.");
            SCANNER.nextLine();
        }
    }

    public static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return SCANNER.nextLine();
    }

    public static boolean leerSiNo(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String respuesta = SCANNER.nextLine().trim();

            if (respuesta.equalsIgnoreCase("s") ||
                respuesta.equalsIgnoreCase("si")) {
                return true;
            }

            if (respuesta.equalsIgnoreCase("n") ||
                respuesta.equalsIgnoreCase("no")) {
                return false;
            }

            System.out.println("Error: responde S o N.");
        }
    }
}