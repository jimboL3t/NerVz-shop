package ProductmenuV10;

import java.util.ArrayList;

public class ProductManager {
    private ArrayList<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public void showProducts() {
        if (products.isEmpty()) {
            System.out.println("Products data is empty");
            return;
        } else {
            for (Product p : products) {
                System.out.println(p);
            }
        }
        System.out.println();
    }

    public boolean productNameExists(String name) {
        for (Product p : products) {
            if (p.getName().equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;

    }

    public boolean productIdExists(int id) {
        for (Product p : products) {
            if (p.getID() == id) {
                return true;
            }
        }
        return false;
    }

    public Product searchProductByName(String name) {

        for (Product p : products) {
            if (p.getName().equalsIgnoreCase(name)) {
                return p;
            }
        }
        return null;
    }

    public Product searchProductByID(int id) {

        for (Product p : products) {
            if (p.getID() == id) {
                return p;
            }
        }
        return null;
    }

    public boolean deleteProductByName(String name) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getName().equalsIgnoreCase(name)) {
                products.remove(i);
                return true;
            }
        }
        return false;
    }

    public boolean deleteProductById(int id) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getID() == id) {
                products.remove(i);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Product> getProducts() {
        return products;
    }

}
