package ProductmenuV10;

import java.util.Scanner;

public class ManufacturerMenu {
    private Scanner sc;
    // private ProductManager pManager;
    private ManufacturerManager mManager;

    public ManufacturerMenu(Scanner sc, ManufacturerManager mManager) {
        this.sc = sc;
        // this.pManager = pManager;
        this.mManager = mManager;
    }

    public void showMenu() {
        int manufacturerMenuChoice;
        do {
            System.out.println("--- NerVz Manucturers ---");
            System.out.println();
            System.out.println("1. Add Manucaturer");
            System.out.println("2. Show Manufacturers");
            System.out.println("3. Edit Manufacturer");
            System.out.println("4. Delete Manufacturer");
            System.out.println("0. Previous menu");
            System.out.println();
            manufacturerMenuChoice = TryRead.readInt(sc);
            switch (manufacturerMenuChoice) {
                case 1:
                    addManufacturer();
                    break;
                case 2:
                    mManager.showManufacturers();
                    break;
                case 3:
                    editManufacturer();
                    break;
                case 4:
                    deleteManufacturer();
                    break;
                case 0:
                    break;

                default:
                    System.out.println("Invalid input... Aborting...");
                    break;
            }
        } while (manufacturerMenuChoice != 0);
        return;

    }

    public void addManufacturer() {
        String manufacturerEmail, manufacturerName;
        int manufacturerID;
        System.out.println("Set Manufacturer's name");
        manufacturerName = TryRead.readString(sc);
        if (mManager.manufacturerNameExists(manufacturerName)) {
            System.out.println("Manufacturer's name already exists... aborting");
            System.out.println();
            return;
        }
        System.out.println("Enter manufacturer's ID");
        manufacturerID = TryRead.readInt(sc);
        if (mManager.manufacturerIdExists(manufacturerID)) {
            System.out.println("This ID is already in use.. aborting");
            System.out.println();
            return;
        }
        System.out.println("Enter manufacturer's e-mail");
        manufacturerEmail = TryRead.readString(sc);
        Manufacturer m = new Manufacturer(manufacturerID, manufacturerName, manufacturerEmail);
        mManager.addManufacturer(m);
        return;

    }

    public void editManufacturer() {
        int editChoice, editEmailChoice, editManufacturerChoice, manufacturerID, editNameAndMailChoice;
        String manufacturerEmail, manufacturerName;
        System.out.println("Edit manufacturer's");
        System.out.println("1. Name");
        System.out.println("2. E-mail");
        System.out.println("3. Both");
        System.out.println("0. Return to previous menu");
        System.out.println();
        editChoice = TryRead.readInt(sc);
        switch (editChoice) {
            case 1:
                System.out.println("Search manufacturer by:");
                System.out.println("1. ID");
                System.out.println("2. Name");
                System.out.println("0. Return to previous menu");
                System.out.println();
                editManufacturerChoice = TryRead.readInt(sc);
                switch (editManufacturerChoice) {
                    case 1:// Edit name by ID
                        mManager.showManufacturers();
                        System.out.println("Give manufacturer's ID to modify its name");
                        manufacturerID = TryRead.readInt(sc);
                        Manufacturer ms = mManager.searchManufacturerByID(manufacturerID);
                        if (ms != null) {
                            System.out.println("Give manufacturer's new name");
                            manufacturerName = TryRead.readString(sc);

                            if (mManager.manufacturerNameExists(manufacturerName)) {
                                System.out.println("Name already exists");
                            } else {
                                ms.setName(manufacturerName);
                                System.out.println("Manufacturer name updated");
                            }
                        } else {
                            System.out.println("Manufacturer not found");
                        }
                        break;
                    case 2:// Edit name by name
                        mManager.showManufacturers();
                        System.out.println("Give manufacturer's name to modify its name");
                        manufacturerName = TryRead.readString(sc);
                        Manufacturer md = mManager.searchManufacturerByName(manufacturerName);
                        if (md != null) {
                            System.out.println("Give manufacturer's new name");
                            manufacturerName = TryRead.readString(sc);

                            if (mManager.manufacturerNameExists(manufacturerName)) {
                                System.out.println("Name already exists");
                            } else {
                                md.setName(manufacturerName);
                                System.out.println("Manufacturer name updated");
                            }
                        } else {
                            System.out.println("Manufacturer not found");
                        }
                        break;
                    case 0:
                        break;

                    default:
                        System.out.println("Invalid input");
                        break;
                }
                break;
            case 2:// Edit Email
                System.out.println("Search manufacturer by:");
                System.out.println("1. ID");
                System.out.println("2. Name");
                System.out.println("0. Return to previous menu");
                System.out.println();
                editEmailChoice = TryRead.readInt(sc);
                switch (editEmailChoice) {
                    case 1:// Edit Email by ID
                        mManager.showManufacturers();
                        System.out.println("Give manufacturer's ID to modify its E-mail");
                        manufacturerID = TryRead.readInt(sc);
                        Manufacturer ms = mManager.searchManufacturerByID(manufacturerID);
                        if (ms != null) {
                            System.out.println("Give manufacturer's new E-mail");
                            manufacturerEmail = TryRead.readString(sc);
                            ms.setEmail(manufacturerEmail);
                        } else {
                            System.out.println("Manufacturer not found");
                        }
                        break;
                    case 2:// Edit Email by manufacturer's name
                        mManager.showManufacturers();
                        System.out.println("Give manufacturer's name to modify its E-mail");
                        manufacturerName = TryRead.readString(sc);
                        Manufacturer md = mManager.searchManufacturerByName(manufacturerName);
                        if (md != null) {
                            System.out.println("Give manufacturer's new Email");
                            manufacturerEmail = TryRead.readString(sc);
                            md.setEmail(manufacturerEmail);
                            System.out.println("Manufacturer Email updated");

                        } else {
                            System.out.println("Manufacturer not found");
                        }
                        break;
                    case 0:
                        break;

                    default:
                        System.out.println("Invalid input");
                        break;
                }
                break;
            case 3:// Edit manufacturer's name and Email
                System.out.println("Search manufacturer by:");
                System.out.println("1. ID");
                System.out.println("2. Name");
                System.out.println("0. Return to previous menu");
                System.out.println();
                editNameAndMailChoice = TryRead.readInt(sc);
                switch (editNameAndMailChoice) {
                    case 1:// By ID
                        mManager.showManufacturers();
                        System.out.println("Give manufacturer's ID to modify its name and Email");
                        manufacturerID = TryRead.readInt(sc);
                        Manufacturer ms = mManager.searchManufacturerByID(manufacturerID);
                        if (ms != null) {
                            System.out.println("Give manufacturer's new name");
                            manufacturerName = TryRead.readString(sc);

                            if (mManager.manufacturerNameExists(manufacturerName)) {
                                System.out.println("Name already exists");
                            } else {
                                ms.setName(manufacturerName);
                                System.out.println("Give manufacturer's new Email");
                                manufacturerEmail = TryRead.readString(sc);
                                ms.setEmail(manufacturerEmail);
                                System.out.println("Manufacturer name and Email updated");
                            }
                        } else {
                            System.out.println("Manufacturer not found");
                        }
                        break;
                    case 2:// By manufacturer's name
                        mManager.showManufacturers();
                        System.out.println("Give manufacturer's name to modify its name and Email");
                        manufacturerName = TryRead.readString(sc);
                        Manufacturer md = mManager.searchManufacturerByName(manufacturerName);
                        if (md != null) {
                            System.out.println("Give manufacturer's new name");
                            manufacturerName = TryRead.readString(sc);

                            if (mManager.manufacturerNameExists(manufacturerName)) {
                                System.out.println("Name already exists");
                            } else {
                                md.setName(manufacturerName);
                                System.out.println("Give Manufacturer's new Email");
                                manufacturerEmail = TryRead.readString(sc);
                                md.setEmail(manufacturerEmail);
                                System.out.println("Manufacturer name updated");
                            }
                        } else {
                            System.out.println("Manufacturer not found");
                        }
                        break;
                    case 0:
                        break;

                    default:
                        System.out.println("Invalid input");
                        break;
                }
                break;
            case 0:
                break;

            default:
                System.out.println("Invalid input... Aborting...");
                break;
        }
        return;

    }

    public void deleteManufacturer() {
        int deleteChoice, manufacturerID;
        String manufacturerName;
        System.out.println("Delete manufacturer by: ");
        System.out.println("1. ID");
        System.out.println("2. Name");
        System.out.println("0. Previous menu");
        deleteChoice = TryRead.readInt(sc);
        switch (deleteChoice) {
            case 1:
                mManager.showManufacturers();
                System.out.println("Give manufacturer's ID to delete");
                manufacturerID = TryRead.readInt(sc);
                if (mManager.searchManufacturerByID(manufacturerID) != null) {
                    mManager.deleteManufacturerById(manufacturerID);
                    System.out.println("Manufacturer deleted succesfully");
                    System.out.println();
                } else {
                    System.out.println("Manufacturer ID not found nor deleted");
                    System.out.println();
                }
                break;
            case 2:
                mManager.showManufacturers();
                System.out.println("Give manufacturer's name to delete");
                manufacturerName = TryRead.readString(sc);
                if (mManager.searchManufacturerByName(manufacturerName) != null) {
                    mManager.deleteManufacturerByName(manufacturerName);
                    System.out.println("Manufacturer deleted succesfully");
                    System.out.println();
                } else {
                    System.out.println("Manufacturer name not found nor deleted");
                    System.out.println();
                }
                break;

            default:
                System.out.println("Invalid input... Aborting...");
                break;
        }
        return;

    }

}
