import java.time.LocalDateTime;

public class FinancialAsset {

    private String assetSymbol;
    private String assetType;
    private double livePrice;
    private LocalDateTime lastUpdatePrice;


    public FinancialAsset(String assetSymbol, String assetType){

        this.assetSymbol = assetSymbol;
        this.assetType = assetType;
        this.livePrice = 0.00;
        this.lastUpdatePrice = LocalDateTime.now();

    }

    public String getAssetSymbol() {
        return assetSymbol;
    }

    public String getAssetType() {
        return assetType;
    }

    public LocalDateTime getLastUpdatePrice() {
        return lastUpdatePrice;
    }

    public double getLivePrice() {
        return livePrice;
    }


    public void setLivePrice(double newPrice) {
        if(newPrice<0){
            System.out.println("Price cannot be less than 0");
        }
        else{
            this.livePrice = newPrice;
            this.lastUpdatePrice = LocalDateTime.now();
        }

    }

    @Override
    public String toString() {
        // Burada objenin içindeki verileri (private değişkenleri) birleştirip okunaklı bir metin (String) dönüyoruz.
        return  "Symbol=" + this.assetSymbol +
                "\nType=" + this.assetType +
                "\nPrice=" + this.livePrice +
                "\nLast Update=" + this.lastUpdatePrice;
    }
}
