package ProductmenuV10;

public class Cellphone extends Product {
    private int megapixels;
    private String color;

    Cellphone(int ID, String name, Manufacturer manufacturer, double price, int quantity, int megapixels,
            String color) {
        super(ID, name, manufacturer, price, quantity);
        this.megapixels = megapixels;
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public int getMegapixels() {
        return megapixels;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setMegapixels(int megapixels) {
        this.megapixels = megapixels;
    }

    @Override
    public String toString() {
        return "Cellphone [" + super.toString() + ", Megapixels=" + megapixels + ", color=" + color + "]";
    }
}
