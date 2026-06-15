package ProductmenuV10;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class FileStorageManager {
    private static final String MANUFACTURERS_FILE = "data/manufacturers.txt";
    private static final String PRODUCTS_FILE = "data/products.txt";
    private static final String SALES_FILE = "data/sales.txt";

    public void saveManufacturers(ManufacturerManager mManager) {
        new java.io.File("data").mkdirs();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(MANUFACTURERS_FILE))) {
            for (Manufacturer m : mManager.getManufacturers()) {
                writer.write(m.getID() + ";" + m.getName() + ";" + m.getEmail());
                writer.newLine();
            }
            System.out.println("Manufacturers saved");
        } catch (IOException e) {
            System.out.println("");
        }
    }

    public void saveProducts(ProductManager pManager, ManufacturerManager mManager) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(PRODUCTS_FILE))) {
            for (Product pr : pManager.getProducts()) {
                if (pr instanceof Computer) {
                    Computer c = (Computer) pr;
                    writer.write("COMPUTER;" + c.getID() + ";" + c.getName() + ";" + c.getManufacturer().getID() + ";"
                            + c.getPrice() + ";" + c.getQuantity() + ";" + c.getRamSize() + ";"
                            + c.getStoragSize());
                } else if (pr instanceof Cellphone) {
                    Cellphone cl = (Cellphone) pr;
                    writer.write("CELLPHONE;" + cl.getID() + ";" + cl.getName() + ";" + cl.getManufacturer().getID()
                            + ";" + cl.getPrice() + ";" + cl.getQuantity() + ";" + cl.getMegapixels() + ";"
                            + cl.getColor());
                }
                writer.newLine();
            }
            System.out.println("Products saved");
        } catch (IOException e) {
            System.out.println("Error saving products");
        }
    }

    public void saveSales(SaleManager sManager, ProductManager pManager) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(SALES_FILE))) {
            for (Sale s : sManager.getSales()) {
                Sale sl = (Sale) s;
                writer.write(sl.getSaleID() + ";" + sl.getProduct().getID() + ";" + sl.getQuantitySold() + ";"
                        + sl.getSalePrice() + ";" + sl.getTimestamp());
                writer.newLine();

            }
            System.out.println("Sales saved");

        } catch (IOException e) {
            System.out.println("Error saving sales");
        }

    }

    public void loadManufacturers(ManufacturerManager mManager) {
        try (BufferedReader reader = new BufferedReader(new FileReader(MANUFACTURERS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                String email = parts[2];
                Manufacturer m = new Manufacturer(id, name, email);
                mManager.addManufacturer(m);
            }
            System.out.println("Manufacturers loaded");
            System.out.println();
        } catch (IOException e) {
            System.out.println("File not found");
        } catch (NumberFormatException e) {
            System.out.println("Wrong format");
        }
    }

    public void loadProducts(ProductManager pManager, ManufacturerManager mManager) {
        try (BufferedReader reader = new BufferedReader(new FileReader(PRODUCTS_FILE))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                String type = parts[0];
                int ID = Integer.parseInt(parts[1]);
                String name = parts[2];
                int manID = Integer.parseInt(parts[3]);
                double price = Double.parseDouble(parts[4]);
                int quantity = Integer.parseInt(parts[5]);
                Manufacturer m = mManager.searchManufacturerByID(manID);
                if (m == null) {
                    System.out.println("Manufacturer not found for product: " + name);
                    continue;
                }
                if (type.equalsIgnoreCase("COMPUTER")) {
                    String ram = parts[6];
                    String storage = parts[7];
                    Product p = new Computer(ID, name, m, price, quantity, ram, storage);
                    pManager.addProduct(p);
                } else if (type.equalsIgnoreCase("CELLPHONE")) {
                    int megapixel = Integer.parseInt(parts[6]);
                    String color = parts[7];

                    Product p = new Cellphone(ID, name, m, price, quantity, megapixel, color);
                    pManager.addProduct(p);
                }
            }
            System.out.println("Products loaded");
        } catch (IOException e) {
            System.out.println("Problem loading products");
        }
    }

    public void loadSales(SaleManager sManager, ProductManager pManager) {

        try (BufferedReader reader = new BufferedReader(new FileReader(SALES_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split(";");
                int saleID = Integer.parseInt(parts[0]);
                int productID = Integer.parseInt(parts[1]);
                int quantitySold = Integer.parseInt(parts[2]);
                double salePrice = Double.parseDouble(parts[3]);
                LocalDateTime timestamp = LocalDateTime.parse(parts[4]);
                Product product = pManager.searchProductByID(productID);
                Sale s = new Sale(saleID, product, quantitySold, salePrice, timestamp);
                sManager.addSale(s);
            }

        } catch (IOException e) {
            System.out.println("Error loading sales");
        }
    }

}
