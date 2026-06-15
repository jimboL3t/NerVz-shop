package ProductmenuV10;

import java.util.Scanner;

public class StatisticsMenu {
    private Scanner sc;
    private SaleManager sManager;
    private ManufacturerManager mManager;

    public StatisticsMenu(Scanner sc, SaleManager sManager, ManufacturerManager mManager) {
        this.sc = sc;
        this.sManager = sManager;
    }

    public void showMenu() {
        int statisticChoice;

        do {
            System.out.println("Statistics menu");
            System.out.println();
            System.out.println("1. Total sales");
            System.out.println("2. Sales by category");
            System.out.println("3. Sales by manufacturer");
            System.out.println("4. Total revenue");
            System.out.println("0. Previous menu");
            System.out.println();
            statisticChoice = TryRead.readInt(sc);
            switch (statisticChoice) {
                case 1:
                    totalSales();
                    break;
                case 2:
                    salesByCategory();
                    break;
                case 3:
                    salesByManufacturer();
                    break;
                case 4:
                    getTotalRevenues();
                    break;
                case 0:
                    break;

                default:
                    System.out.println("Invalid option... Aborting...");
                    System.out.println();
                    break;
            }
        } while (statisticChoice != 0);
    }

    public void totalSales() {
        System.out.println("Total sales: " + sManager.getSales().size());
    }

    public void salesByCategory() {
        int computerSales = 0, cellphoneSales = 0;
        for (Sale sale : sManager.getSales()) {
            Product product = sale.getProduct();
            if (product instanceof Comparable) {
                computerSales += sale.getQuantitySold();
            } else if (product instanceof Cellphone) {
                cellphoneSales += sale.getQuantitySold();
            }
        }
        System.out.println("Computer sales: " + computerSales);
        System.out.println("Cellphone sales: " + cellphoneSales);
        System.out.println("Total products sold: " + (computerSales + cellphoneSales));
        System.out.println();

    }

    public void salesByManufacturer() {
        String manufacturerName;
        int total = 0;
        System.out.println("Give manufacturer name:");
        System.out.println();
        mManager.showManufacturers();
        manufacturerName = TryRead.readString(sc);
        for (Sale sale : sManager.getSales()) {
            Product pr = sale.getProduct();
            if (pr.getManufacturer().getName().equalsIgnoreCase(manufacturerName)) {
                total += sale.getQuantitySold();
            }
        }
        System.out.println("Sales for manufacturer " + manufacturerName + ": " + total);
    }

    public void getTotalRevenues() {
        double total = 0;
        for (Sale sale : sManager.getSales()) {
            total += sale.getSalePrice() * sale.getQuantitySold();
        }
        System.out.println("Total revenue: " + total);
    }
}
