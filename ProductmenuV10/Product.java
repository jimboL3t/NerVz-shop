package ProductmenuV10;

public class Product {
    private int ID;
    private String name;
    private Manufacturer manufacturer;
    private double price;
    private int quantity;

    Product(int ID, String name, Manufacturer manufacturer, double price, int quantity) {
        this.ID = ID;
        this.name = name;
        this.manufacturer = manufacturer;
        this.price = price;
        this.quantity = quantity;
    }

    public int getID() {
        return ID;
    }

    public Manufacturer getManufacturer() {
        return manufacturer;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setID(int iD) {
        ID = iD;
    }

    public void setManufacturer(Manufacturer manufacturer) {
        this.manufacturer = manufacturer;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Product [ID=" + ID + ", name=" + name + ", manufacturer=" + manufacturer.getName() + ", price=" + price
                + ", quantity=" + quantity + " ]";
    }

}
