package week03.invoice;

public class Invoice {
    private String partNumber;
    private String partDescription;
    private int purchaseQuantity;
    private double itemPrice;

    public Invoice(String partNumber, String partDescription, int purchaseQuantity, double itemPrice) {
        this.partNumber = partNumber;
        this.partDescription = partDescription;
        this.purchaseQuantity = purchaseQuantity;
        this.itemPrice = itemPrice;
    }

    public String getPartNumber() {
        return this.partNumber;
    }

    public void setPartNumber(String partNumber) {
        this.partNumber = partNumber;
    }

    public String getPartDescription() {
        return this.partDescription;
    }

    public void setPartDescription(String partDescription) {
        this.partDescription = partDescription;
    }

    public int getPurchaseQuantity() {
        return this.purchaseQuantity;
    }

    public void setPurchaseQuantity(int purchaseQuantity) {
        if (purchaseQuantity < 0) {
            this.purchaseQuantity = 0;
        } else {
            this.purchaseQuantity = purchaseQuantity;
        }
    }

    public double getItemPrice() {
        return this.itemPrice;
    }

    public void setItemPrice(double itemPrice) {
        if (itemPrice < 0.0) {
            this.itemPrice = 0.0;
        } else {
            this.itemPrice = itemPrice;
        }
    }
}
