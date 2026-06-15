package ProductmenuV10;

import java.util.ArrayList;

public class SaleManager {
    private ArrayList<Sale> sales = new ArrayList<>();

    private int nextSaleID = 1;

    public int getNextSaleID() {
        return nextSaleID++;
    }

    public boolean addSale(Sale sl) {
        sales.add(sl);
        return true;

    }

    public void showSales() {
        if (sales.isEmpty()) {
            System.out.println("Sales table is empty");
            return;
        } else {
            for (Sale s : sales) {
                System.out.println(s);
            }
        }

    }

    public ArrayList<Sale> getSales() {
        return sales;
    }

}
