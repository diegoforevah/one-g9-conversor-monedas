package lad.com.alura.conversor_moneda;

import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class MenuConversor {
    private final ConversorServicio servicio = new ConversorServicio();

    List<String[]> monedas = servicio.obtenerMonedas(false);

    public void mostrar() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n=== BIENVENID@ AL CONVERSOR DE MONEDAS ===\n");

        int index = 0;
        for (String[] mnd : monedas) {
            System.out.printf("%d. %s - %s%n",
                    index + 1,
                    mnd[0],
                    mnd[1]);
            index++;
        }

        int opcion1 = -1;
        String texto = "Ingrese la opción de la primera moneda (Nro.): ";
        System.out.printf("\n%s", texto);
        while (opcion1 == -1) {
            opcion1 = seleccionarMoneda(scanner, texto);
        }

        double monto = -1;
        texto = "Ingrese el monto a convertir (Nro.): ";
        System.out.print(texto);
        while (monto <= 0) {
            monto = seleccionarMonto(scanner, texto);
        }

        int opcion2 = -1;
        texto = "Ingrese la opción de la moneda a la que quieres convertir (Nro.): ";
        System.out.print(texto);
        while (opcion2 == -1) {
            opcion2 = seleccionarMoneda(scanner, texto);
        }

        String[] moneda1 = monedas.get(opcion1);
        String[] moneda2 = monedas.get(opcion2);

        String resultado = servicio.convertir(
                moneda1[0], moneda1[1],
                moneda2[0], moneda2[1],
                monto);

        System.out.print("\n" + resultado);

        System.out.print("\n¿Deseas hacer otra conversión? (S): ");
        String respuesta = scanner.next();
        if (Objects.equals(respuesta.toLowerCase(), "s"))
            mostrar();

        scanner.close();
    }

    private int seleccionarMoneda(Scanner scanner, String texto) {
        try {
            String input = scanner.next();
            int opcion = Integer.parseInt(input) - 1;

            if (opcion >= 0 && opcion < monedas.size()) {
                return opcion;
            }
        } catch (NumberFormatException _){}

        System.out.print(texto);
        return -1;
    }

    private double seleccionarMonto(Scanner scanner, String texto) {
        try {
            String input = scanner.next();
            double monto = Double.parseDouble(input);

            if (monto >= 0) {
                return monto;
            }
        } catch (NumberFormatException _){}

        System.out.print(texto);
        return -1;
    }
}
