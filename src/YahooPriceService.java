import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class YahooPriceService implements PriceFetcher {

    @Override
    public double fetchPrice(String assetSymbol) {
        // Yahoo Finance API Endpoint for real-time market data
        String url = "https://query1.finance.yahoo.com/v8/finance/chart/" + assetSymbol;

        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36")
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            String responseBody = response.body();

            // Yahoo JSON formatında fiyat şu şekilde gelir: "regularMarketPrice":2450.50,
            // Ekmeği "regularMarketPrice": kısmından ikiye bölüyoruz
            String[] parts = responseBody.split("\"regularMarketPrice\":");

            if (parts.length > 1) {
                // Sağ tarafı alıyoruz ve virgüle kadar olan kısmı (sadece sayıyı) kesiyoruz
                String rightSide = parts[1];
                String priceString = rightSide.split(",")[0];

                return Double.parseDouble(priceString);
            }

            return 0.0; // Fiyat bulunamazsa

        } catch (Exception e) {
            System.out.println("Network error while fetching from Yahoo for: " + assetSymbol);
            return 0.0;
        }
    }
}