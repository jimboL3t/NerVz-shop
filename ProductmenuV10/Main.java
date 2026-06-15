package ProductmenuV10;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ManufacturerManager mManager = new ManufacturerManager();
        FileStorageManager storage = new FileStorageManager();
        storage.loadManufacturers(mManager);
        ProductManager pManager = new ProductManager();
        storage.loadProducts(pManager, mManager);
        SaleManager sManager = new SaleManager();
        storage.loadSales(sManager, pManager);

        ManufacturerMenu manufacturerMenu = new ManufacturerMenu(sc, mManager);
        ProductMenu productMenu = new ProductMenu(sc, pManager, mManager);
        SaleMenu saleMenu = new SaleMenu(sc, pManager, sManager);
        StatisticsMenu statisticsMenu = new StatisticsMenu(sc, sManager, mManager);

        int choice;

        do {
            System.out.println("---\tNerVz shop\t---");
            System.out.println();
            System.out.println("1. Manufacturer Management");
            System.out.println("2. Product Management");
            System.out.println("3. Sales Management");
            System.out.println("4. Statistics");
            System.out.println();
            System.out.println("0. Exit NerV shop");
            System.out.println();
            choice = TryRead.readInt(sc);
            switch (choice) {
                case 1:
                    manufacturerMenu.showMenu();
                    break;
                case 2:
                    productMenu.showMenu();
                    break;
                case 3:
                    saleMenu.showMenu();
                    break;
                case 4:
                    statisticsMenu.showMenu();
                    break;
                case 0:
                    System.out.println("Bye Bye from NerV");
                    System.out.println();
                    System.out.println();
                    break;

                default:
                    System.out.println("Invalid option");
                    break;
            }

        } while (choice != 0);
        storage.saveManufacturers(mManager);
        storage.saveProducts(pManager, mManager);
        storage.saveSales(sManager, pManager);
        sc.close();

    }

}
