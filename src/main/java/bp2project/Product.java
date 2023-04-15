package bp2project;

enum Category {
    INCOME, EXPENSE
}

public class Product {
    private Integer id;
    private Category category;
    private String name;
    private int amount;
    private String unit;
    private float sellingPrice;
    private float KDVRate;
    private double totalPrice;

    public Product(Integer id, Category category, String name, int amount, String unit, float sellingPrice, float KDVRate, double totalPrice) {
        this.id = id;
        this.category = category;
        this.name = name;
        this.amount = amount;
        this.unit = unit;
        this.sellingPrice = sellingPrice;
        this.KDVRate = KDVRate;
        this.totalPrice = totalPrice;
    }

    public Integer getId() {
        return id;
    }

    public Category getCategory() {
        return category;
    }

    public String getName() {
        return name;
    }

    public int getAmount() {
        return amount;
    }

    public String getUnit() {
        return unit;
    }

    public float getSellingPrice() {
        return sellingPrice;
    }

    public float getKDVRate() {
        return KDVRate;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

}

