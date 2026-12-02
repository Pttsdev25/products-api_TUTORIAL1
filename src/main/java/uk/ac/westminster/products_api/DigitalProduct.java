package uk.ac.westminster.products_api;

public class DigitalProduct extends Product implements Discountable{
    private String downloadURL;
    private double fileSizeMB;
    private double discountRate = 0;   // 0 = no discount yet

    public DigitalProduct(Long id, String name, double price, String downloadURL,double fileSizeMB) {
        super(id, name, price);
        this.downloadURL = downloadURL;
        this.fileSizeMB = fileSizeMB;
    }

    public DigitalProduct(){}
    //No-arg contsructor allows Jackson to create object from JSON

    public String getDownloadURL() {
        return downloadURL;
    }
    public void setDownloadURL(String downloadURL) {
        this.downloadURL = downloadURL;
    }

    public double getFileSizeMB(){
        return fileSizeMB;
    }
    public void setFileSizeMB(double fileSizeMB){
        this.fileSizeMB=fileSizeMB;
    }

    @Override
    public String getSummary(){
        return "Digital " + getName() + " Download: "+ getDownloadURL();
    }

    @Override
    public void applyDiscount(double rate) {
        if (rate < 0 || rate > 0.20) {
            throw new IllegalArgumentException("Discount must be between 0 and 20%");
        }
        discountRate = rate;
    }

    @Override
    public double getDiscountedPrice() {
        return getPrice() * (1 - discountRate);
    }
}
