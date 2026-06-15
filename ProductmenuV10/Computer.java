package ProductmenuV10;

public class Computer extends Product {
    private String ramSize;
    private String storagSize;

    Computer(int ID, String name, Manufacturer manufacturer, double price, int quantity, String ramSize,
            String storagSize) {
        super(ID, name, manufacturer, price, quantity);
        this.ramSize = ramSize;
        this.storagSize = storagSize;
    }

    public String getRamSize() {
        return ramSize;
    }

    public String getStoragSize() {
        return storagSize;
    }

    public void setRamSize(String ramSize) {
        this.ramSize = ramSize;
    }

    public void setStoragSize(String storagSize) {
        this.storagSize = storagSize;
    }

    @Override
    public String toString() {
        return "Computer [" + super.toString() + ", ramSize=" + ramSize + ", storagSize=" + storagSize + "]";
    }

}
