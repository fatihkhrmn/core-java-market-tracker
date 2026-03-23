import java.util.Objects;

public class MockPriceService implements PriceFetcher {

    @Override
    public double fetchPrice(String assetSymbol) {
        if(Objects.equals(assetSymbol, "BTC")){
            return 80000.00;
        }
        else if(Objects.equals(assetSymbol, "XAU")){
            return 4500.56;
        }
        else{
            return 100.00;
        }
    }
}
