package ProductmenuV10;

import java.time.LocalDateTime;

public class Sale {
    private int saleID;
    private Product product;
    private int quantitySold;
    double salePrice;
    private LocalDateTime timestamp;

    Sale(int saleID, Product product, int quantitySold, double salePrice, LocalDateTime timestamp) {
        this.saleID = saleID;
        this.product = product;
        this.quantitySold = quantitySold;
        this.salePrice = salePrice;
        this.timestamp = timestamp;
    }

    public int getSaleID() {
        return saleID;
    }

    public void setSaleID(int saleID) {
        this.saleID = saleID;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getQuantitySold() {
        return quantitySold;
    }

    public void setQuantitySold(int quantitySold) {
        this.quantitySold = quantitySold;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public double getSalePrice() {
        return salePrice;
    }

    public void setSalePrice(double salePrice) {
        this.salePrice = salePrice;
    }

    @Override
    public String toString() {
        return "Sale [saleID=" + saleID + ", product=" + product + ", quantitySold=" + quantitySold + ", salePrice="
                + salePrice + ", timestamp=" + timestamp + "]";
    }

}
