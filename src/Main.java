public class Main {
    public static void main(String[] args)
    {

        MarketTracker tracker = new MarketTracker();

        tracker.addFetcher("CRYPTO", new BinancePriceService());
        tracker.addFetcher("COMMODITY", new YahooPriceService());
        tracker.addFetcher("STOCK", new YahooPriceService());

        FinancialAsset bitcoin = new FinancialAsset("BTCUSDT", "CRYPTO");
        FinancialAsset ethereum = new FinancialAsset("ETHUSDT", "CRYPTO");
        FinancialAsset gold = new FinancialAsset("GC=F", "COMMODITY");
        FinancialAsset appleStock = new FinancialAsset("AAPL", "STOCK");

        tracker.addAsset(bitcoin);
        tracker.addAsset(ethereum);
        tracker.addAsset(gold);
        tracker.addAsset(appleStock);

        System.out.println("Starting real-time market sync...\n");

        tracker.updateAllPricesAsynchronously();

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\n--- Live Market Analysis ---");
        System.out.println("Highest Priced Asset: " + tracker.getHighestPricedAsset());
    }

        //System.out.println(tracker.getAssetsByType("CRYPTO"));
        //FinancialAsset enPahali = tracker.getHighestPricedAsset();
        //System.out.println("En Pahalı Varlık: " + enPahali);


}