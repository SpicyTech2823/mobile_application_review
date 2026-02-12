package kh.edu.rupp.ite.review;

public class Product {

    private String name;
    private double price;
    private String image;   // must match JSON name exactly

    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getImage() { return image; }
}
