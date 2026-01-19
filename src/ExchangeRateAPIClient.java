import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ExchangeRateAPIClient {



    public TasaDeCambio resultadoDeConversion (String baseCode, String targetCode, double amount) throws IOException, InterruptedException {
        URI direccion = URI.create("https://v6.exchangerate-api.com/v6/6b46d745a0cb0a0d306ff619/pair/" + baseCode + "/" + targetCode + "/" + amount);

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest solicitud = HttpRequest.newBuilder()
                .uri(direccion)
                .build();

        HttpResponse<String> respuesta = client
                .send(solicitud, HttpResponse.BodyHandlers.ofString());

        return new Gson().fromJson(respuesta.body(), TasaDeCambio.class);
    }
}
