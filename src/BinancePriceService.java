import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class BinancePriceService implements PriceFetcher{

    @Override
    public double fetchPrice(String assetSymbol) {
        String url = "https://api.binance.com/api/v3/ticker/price?symbol=" + assetSymbol;

        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            String jsonResponseData = response.body();

            String[] parts = jsonResponseData.split("\"price\":\"");

            if (parts.length > 1) {
                String rightPart = parts[1]; // "85432.10"}`
                String cleanPriceText = rightPart.replace("\"}", "");

                return Double.parseDouble(cleanPriceText);
            }

            return 0.0;

        } catch (Exception e) {
            System.out.println("When requesting "+assetSymbol+ " price, internet connection has lost!");
            return 0.0;
        }
    }
}

