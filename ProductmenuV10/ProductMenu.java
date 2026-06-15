package ProductmenuV10;

import java.util.Scanner;

public class ProductMenu {
    private Scanner sc;
    private ProductManager pManager;
    private ManufacturerManager mManager;

    public ProductMenu(Scanner sc, ProductManager pManager, ManufacturerManager mManager) {
        this.sc = sc;
        this.pManager = pManager;
        this.mManager = mManager;
    }

    public void showMenu() {
        int productMenuChoice;

        do {
            System.out.println("--- NerVz products ---");
            System.out.println();
            System.out.println("1. Add Computer");
            System.out.println("2. Add Cellphone");
            System.out.println("3. Show Products");
            System.out.println("4. Delete Product");
            System.out.println("5. Search Product");
            System.out.println("6. Edit Product");
            System.out.println("0. Previous Menu");
            System.out.println();
            productMenuChoice = TryRead.readInt(sc);
            switch (productMenuChoice) {
                case 1:
                    addComputer();
                    break;
                case 2:
                    addCellphone();
                    break;
                case 3:
                    pManager.showProducts();
                    break;
                case 4:
                    deleteProduct();
                    break;
                case 5:
                    searchProduct();
                    break;
                case 6:
                    editProduct();
                    break;
                case 0:
                    break;

                default:
                    System.out.println("Invalid Option... Aborting");
                    break;
            }
        } while (productMenuChoice != 0);
        return;
    }

    public void addComputer() {
        String computerName, ramSize, storageSize;
        int computerID, computerQuantity;
        double computerPrice;

        int manufacturerID;

        System.out.println("Enter Computer's name");
        computerName = TryRead.readString(sc);
        if (pManager.productNameExists(computerName)) {
            System.out.println("Computer exists... Aborting...");
            System.out.println();
            return;
        }
        System.out.println("Enter Computer's ID");
        computerID = TryRead.readInt(sc);
        if (pManager.productIdExists(computerID)) {
            System.out.println("Product ID exists... Aborting...");
            return;
        }
        System.out.println("Enter Manufacturer ID");
        System.out.println("Manufacturers:");
        mManager.showManufacturers();
        manufacturerID = TryRead.readInt(sc);
        Manufacturer mnfctr = mManager.searchManufacturerByID(manufacturerID);
        if (mnfctr == null) {
            System.out.println("Manufacturer does not exist... Aborting...");
            return;
        }
        System.out.println("Enter Computer's price");
        computerPrice = TryRead.readDouble(sc);
        System.out.println("Enter Computer's quantity");
        computerQuantity = TryRead.readInt(sc);
        System.out.println("Enter Computer's RAM size");
        ramSize = TryRead.readString(sc);
        System.out.println("Enter Computer's storage size");
        storageSize = TryRead.readString(sc);
        Computer c = new Computer(computerID, computerName, mnfctr, computerPrice, computerQuantity,
                ramSize,
                storageSize);
        pManager.addProduct(c);
        System.out.println("Computer stored succesfully");
        System.out.println();

    }

    public void addCellphone() {
        System.out.println("Enter Cellphone's name");

        String cellphoneName, color;
        int cellphoneID, cellphoneQuantity, megapixels;
        double cellphonePrice;

        int manufacturerID;

        cellphoneName = TryRead.readString(sc);
        if (pManager.productNameExists(cellphoneName)) {
            System.out.println("Cellphone exists... Aborting...");
            System.out.println();
            return;
        }
        System.out.println("Enter Cellphone's ID");
        cellphoneID = TryRead.readInt(sc);
        if (pManager.productIdExists(cellphoneID)) {
            System.out.println("Product ID exists... Aborting...");
            return;
        }
        System.out.println("Enter Manufacturer ID");
        System.out.println("Manufacturers:");
        mManager.showManufacturers();
        manufacturerID = TryRead.readInt(sc);
        Manufacturer cllmnfctr = mManager.searchManufacturerByID(manufacturerID);
        if (cllmnfctr == null) {
            System.out.println("Manufacturer does not exist... Aborting...");
            return;
        }
        System.out.println("Enter Cellphone's price");
        cellphonePrice = TryRead.readDouble(sc);
        System.out.println("Enter Cellphone's quantity");
        cellphoneQuantity = TryRead.readInt(sc);
        System.out.println("Enter Cellphone's camera megapixels");
        megapixels = TryRead.readInt(sc);
        System.out.println("Enter Cellphone's color");
        color = TryRead.readString(sc);
        Cellphone cl = new Cellphone(cellphoneID, cellphoneName, cllmnfctr, cellphonePrice,
                cellphoneQuantity, megapixels, color);
        pManager.addProduct(cl);
        System.out.println("Cellphone stored succesfully");
        System.out.println();
    }

    public void deleteProduct() {
        int deleteChoice, deleteID;
        String deleteName;
        System.out.println("Delete Product by:");
        System.out.println("1. ID");
        System.out.println("2. Name");
        System.out.println("0. Return to previous menu");
        System.out.println();
        deleteChoice = TryRead.readInt(sc);
        switch (deleteChoice) {
            case 1:
                System.out.println("Enter Product's ID to be deleted");
                deleteID = TryRead.readInt(sc);
                Product product = pManager.searchProductByID(deleteID);
                if (product != null && product.getQuantity() == 0) {
                    pManager.deleteProductById(deleteID);
                } else {
                    System.out.println("Product can't be deleted because quantity in not 0");
                }
                break;
            case 2:
                System.out.println("Enter Product's name to be deleted");
                deleteName = TryRead.readString(sc);
                Product product2 = pManager.searchProductByName(deleteName);
                if (product2 != null && product2.getQuantity() == 0) {
                    pManager.deleteProductByName(deleteName);
                } else {
                    System.out.println("Product can't be deleted because quantity in not 0");
                }

                break;
            case 0:
                break;

            default:
                System.out.println("Invalid option... Aborting...");
                break;
        }

    }

    public void searchProduct() {
        int searchChoice, searchID;
        String searchName;
        System.out.println("Search Product by:");
        System.out.println("1. ID");
        System.out.println("2. Name");
        System.out.println("0. Previous menu");
        System.out.println();
        searchChoice = TryRead.readInt(sc);
        switch (searchChoice) {
            case 1:
                System.out.println("Input products ID in search:");
                System.out.println();
                searchID = TryRead.readInt(sc);
                Product foundID = pManager.searchProductByID(searchID);
                if (foundID != null) {
                    System.out.println(foundID);
                } else {
                    System.out.println("Product does not exist");
                }
                break;
            case 2:
                System.out.println("Input Product's name in search:");
                System.out.println();
                searchName = TryRead.readString(sc);
                Product foundname = pManager.searchProductByName(searchName);

                if (foundname != null) {
                    System.out.println(foundname);
                } else {
                    System.out.println("Product does not exist");
                }
                break;
            case 0:
                break;
            default:
                System.out.println("invalid option... Aborting..");
                break;
        }
    }

    public void editProduct() {
        int editChoice, searchID;
        String searchName;
        System.out.println("Edit Product by:");
        System.out.println("1. ID");
        System.out.println("2. Name");
        System.out.println("0. Previous menu");
        editChoice = TryRead.readInt(sc);
        switch (editChoice) {
            case 1:
                System.out.println("Input Product's ID to edit");
                searchID = TryRead.readInt(sc);
                Product productByID = pManager.searchProductByID(searchID);
                if (productByID == null) {
                    System.out.println("Product does not exist... aborting...");
                    return;
                }
                editSelectedProduct(productByID);
                break;
            case 2:
                System.out.println("Input Product's name to edit");
                searchName = TryRead.readString(sc);
                Product productByName = pManager.searchProductByName(searchName);
                if (productByName == null) {
                    System.out.println("Product does not exist... aborting...");
                    return;
                }
                editSelectedProduct(productByName);
                break;
            case 0:
                break;

            default:
                System.out.println("Invalid option... Aborting");
                break;
        }
    }

    private void editSelectedProduct(Product pr) {
        int editChoice, newManufacturerID, newQuantity, newMegapixel;
        String newName, newRam, newColor, newStorage;
        double newPrice;
        System.out.println("What do you want to edit from product:");
        System.out.println("1. Name");
        System.out.println("2. Manufacturer");
        System.out.println("3. Price");
        System.out.println("4. Quantity");
        if (pr instanceof Computer) {
            System.out.println("5. RAM size");
            System.out.println("6. Storage size");
        } else if (pr instanceof Cellphone) {
            System.out.println("5. Megapixels");
            System.out.println("6. Color");
        }
        System.out.println("7. All");
        System.out.println("0. Return to previous menu");
        editChoice = TryRead.readInt(sc);
        switch (editChoice) {
            case 1:
                System.out.println("Give new Product's name");
                newName = TryRead.readString(sc);
                if (pManager.productNameExists(newName)) {
                    System.out.println("Name already exists.. Aborting...");
                    return;
                }
                pr.setName(newName);
                System.out.println("Name successfully changed");
                break;
            case 2:
                mManager.showManufacturers();
                System.out.println("Give new Manufacturer's ID");
                newManufacturerID = TryRead.readInt(sc);
                Manufacturer newManufacturer = mManager.searchManufacturerByID(newManufacturerID);
                if (newManufacturer == null) {
                    System.out.println("Manufacturer ID does not exist... Aborting...");
                    return;
                }
                pr.setManufacturer(newManufacturer);
                System.out.println("Product's Manufacturer changed successfully");
                break;
            case 3:
                System.out.println("Give Product's new price");
                newPrice = TryRead.readDouble(sc);
                pr.setPrice(newPrice);
                System.out.println("Price successfully changed");
                break;
            case 4:
                System.out.println("Give product's new quantity");
                newQuantity = TryRead.readInt(sc);
                pr.setQuantity(newQuantity);
                System.out.println("Quantity successfully changed");
                break;
            case 5:
                if (pr instanceof Cellphone) {
                    System.out.println("Give Cellphone's new Megapixels");
                    newMegapixel = TryRead.readInt(sc);
                    Cellphone cl = (Cellphone) pr;
                    cl.setMegapixels(newMegapixel);
                } else if (pr instanceof Computer) {
                    System.out.println("Give Computer's new RAM size");
                    newRam = TryRead.readString(sc);
                    Computer cm = (Computer) pr;
                    cm.setRamSize(newRam);
                }
                break;
            case 6:
                if (pr instanceof Cellphone) {
                    System.out.println("Give Cellphone's new color");
                    newColor = TryRead.readString(sc);
                    Cellphone cl = (Cellphone) pr;
                    cl.setColor(newColor);
                } else if (pr instanceof Computer) {
                    System.out.println("Give Computer's new storage size");
                    newStorage = TryRead.readString(sc);
                    Computer cm = (Computer) pr;
                    cm.setStoragSize(newStorage);
                }
                break;
            case 0:
                break;

            default:
                System.out.println("Invalid option... Aborting");
                break;
        }
    }

}
