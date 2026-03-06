package lad.com.alura.conversor_moneda;

import java.util.ArrayList;
import java.util.List;

public class ConversorServicio {
    OperacionesAPI api = new OperacionesAPI();

    static String[] monedasPopulares = {
            "USD", "PEN", "MXN", "CLP", "ARS",
            "EUR", "JPY", "GBP", "AUD", "CAD",
    };

    public List<String[]> obtenerMonedas(boolean mostrarTodo) {
        List<String[]> todas = api.MonedasDisponibles();

        if (mostrarTodo) {
            return todas;
        }

        List<String[]> favoritas = new ArrayList<>();

        for (String codigoPopular : monedasPopulares) {
            for (String[] moneda : todas)
                if (moneda[0].equals(codigoPopular)) {
                    favoritas.add(moneda);
                    break;
                }
        }

        return favoritas;
    }

    public String convertir(String codigo1, String nombre1,
            String codigo2, String nombre2,
            double monto) {

        double tasa = api.ObtenerTasa(codigo1, codigo2);
        double resultado = monto * tasa;

        return """
                %.2f %s (%s)
                convertidos al cambio son:
                %.2f %s (%s)
                """.formatted(monto, codigo1, nombre1, resultado, codigo2, nombre2);
    }
}