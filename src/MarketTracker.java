import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

public class MarketTracker {

    private Map<String, PriceFetcher> fetcherRegistry;
    private Map<String, FinancialAsset> assets;

    public MarketTracker(){
        this.fetcherRegistry = new HashMap<>();
        this.assets = new ConcurrentHashMap<>();    }

    public void addAsset(FinancialAsset asset){

        assets.put(asset.getAssetSymbol(),asset);

    }

    public void addFetcher(String assetType, PriceFetcher fetcher) {
        fetcherRegistry.put(assetType, fetcher);
    }

    public void updateAllPricesAsynchronously(){
        ExecutorService executor = Executors.newFixedThreadPool(10);

        for(FinancialAsset asset : assets.values()){
            executor.submit(() -> {
                String symbol = asset.getAssetSymbol();
                String type = asset.getAssetType();

                PriceFetcher suitableFetcher = fetcherRegistry.get(type);

                if (suitableFetcher != null) {
                    double newPrice = suitableFetcher.fetchPrice(symbol);
                    asset.setLivePrice(newPrice);

                    System.out.println(Thread.currentThread().getName() + " updated: " + symbol + " -> " + newPrice);
                } else {
                    System.out.println("Warning: No suitable fetcher found for symbol: " + symbol + " (Type: " + type + ")");
                }

            });
        }
        executor.shutdown();
        try {
            executor.awaitTermination(10, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            System.out.println("Error occurred or timeout reached while updating prices!");        }
    }





    public List<FinancialAsset> getAssetsByType(String targetType) {
        return assets.values().stream()
                .filter(asset -> asset.getAssetType().equals(targetType))
                .collect(Collectors.toList());


    }

    public FinancialAsset getHighestPricedAsset() {

        return assets.values().stream()
                .max(Comparator.comparing(FinancialAsset::getLivePrice))
                .orElse(null);
    }
}