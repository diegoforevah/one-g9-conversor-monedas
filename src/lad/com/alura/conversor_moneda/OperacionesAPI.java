package lad.com.alura.conversor_moneda;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class OperacionesAPI {
    private static final String API_KEY = "<COLOCA TU API AQUÍ>";
    private static final String ruta_api = "https://v6.exchangerate-api.com/v6/%s/".formatted(API_KEY);    

    private String Consultar(String endpoint) {
        try {
            String urlFinal = ruta_api + endpoint;

            HttpClient cliente = HttpClient.newHttpClient();
            HttpRequest solicitud = HttpRequest.newBuilder()
                    .uri(URI.create(urlFinal))
                    .GET()
                    .build();
            HttpResponse<String> respuesta = cliente.send(solicitud, HttpResponse.BodyHandlers.ofString());
            return respuesta.body();
        } catch (Exception ex) {
            return "Error al consultar la información: " + ex.getMessage();
        }
    }

    public List<String[]> MonedasDisponibles() {
        String respuesta = Consultar("codes");
        // String respuesta = Consultar("monedas");

        JsonObject root = JsonParser.parseString(respuesta).getAsJsonObject();

        List<String[]> monedas = new ArrayList<>();

        for (JsonElement elemento : root.getAsJsonArray("supported_codes")) {

            String codigo = elemento.getAsJsonArray().get(0).getAsString();
            String nombre = elemento.getAsJsonArray().get(1).getAsString();

            monedas.add(new String[] { codigo, nombre });
        }
        return monedas;
    }

    public double ObtenerTasa(String mon1, String mon2) {
        String ruta_final = "pair/%s/%s".formatted(mon1, mon2);
        // String ruta_final = "tasa/%s/%s".formatted(mon1, mon2);
        String respuesta = Consultar(ruta_final);
        JsonObject root = JsonParser.parseString(respuesta).getAsJsonObject();

        return root.get("conversion_rate").getAsDouble();
    }
}
