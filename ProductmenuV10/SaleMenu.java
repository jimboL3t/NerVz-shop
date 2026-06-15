package ProductmenuV10;

import java.time.LocalDateTime;
import java.util.Scanner;

public class SaleMenu {
    private Scanner sc;
    private ProductManager pManager;
    private SaleManager sManager;

    public SaleMenu(Scanner sc, ProductManager pManager, SaleManager sManager) {
        this.sc = sc;
        this.pManager = pManager;
        this.sManager = sManager;
    }

    public void showMenu() {
        int saleChoice;
        do {
            System.out.println("Sale Management");
            System.out.println();
            System.out.println("1. Sell product by ID");
            System.out.println("2. Show Sales");
            System.out.println("0. Previous menu");
            System.out.println();
            System.out.println();
            saleChoice = TryRead.readInt(sc);
            switch (saleChoice) {
                case 1:
                    sellProduct();
                    break;
                case 2:
                    sManager.showSales();
                    break;
                case 0:
                    break;

                default:
                    System.out.println("Wrong input... Aborting...");
                    break;
            }

        } while (saleChoice != 0);
        return;

    }

    public void sellProduct() {
        int productID, productsToSell, newTotal, newSaleId;
        double timePrice;
        pManager.showProducts();
        System.out.println("Chose product's ID to sell");
        productID = TryRead.readInt(sc);
        Product pr = pManager.searchProductByID(productID);
        if (!pManager.productIdExists(productID)) {
            System.out.println("Wrong product ID... Aborting...");
            return;
        }

        if (pr.getQuantity() <= 0) {
            System.out.println("No products to sell... Aborting...");
            return;
        }
        System.out.println("How many " + pr.getName() + " do you want to sell?");
        productsToSell = TryRead.readInt(sc);
        if (productsToSell <= 0) {
            System.out.println("Invalid quantity... Aborting...");
            return;
        }
        if (productsToSell > pr.getQuantity()) {
            System.out.println("Not enough " + pr.getName() + " to sell... Aborting");
            return;
        } else {
            newTotal = pr.getQuantity() - productsToSell;
            pr.setQuantity(newTotal);
            newSaleId = sManager.getNextSaleID();
            timePrice = pr.getPrice();
            LocalDateTime timestamp = LocalDateTime.now();
            Sale sl = new Sale(newSaleId, pr, productsToSell, timePrice, timestamp);
            sManager.addSale(sl);
            System.out.println("Succesfully sold " + productsToSell + " " + pr.getName());
            System.out.println();
        }

    }

}
