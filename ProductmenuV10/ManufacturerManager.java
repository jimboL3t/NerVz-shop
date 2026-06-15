package ProductmenuV10;

import java.util.ArrayList;

public class ManufacturerManager {
    private ArrayList<Manufacturer> manufacturers = new ArrayList<>();

    public void addManufacturer(Manufacturer manufacturer) {
        manufacturers.add(manufacturer);
    }

    public void showManufacturers() {
        if (manufacturers.isEmpty()) {
            System.out.println("Manufacturers table is empty");
            return;
        } else {
            for (Manufacturer m : manufacturers) {
                System.out.println(m);
            }
        }

    }

    public boolean manufacturerNameExists(String name) {
        for (Manufacturer m : manufacturers) {
            if (m.getName().equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }

    public boolean manufacturerIdExists(int id) {
        for (Manufacturer m : manufacturers) {
            if (m.getID() == id) {
                return true;
            }
        }
        return false;
    }

    public Manufacturer searchManufacturerByName(String name) {
        for (Manufacturer m : manufacturers) {
            if (m.getName().equalsIgnoreCase(name)) {
                return m;
            }
        }
        return null;
    }

    public Manufacturer searchManufacturerByID(int id) {
        for (Manufacturer m : manufacturers) {
            if (m.getID() == id) {
                return m;
            }
        }
        return null;
    }

    public boolean deleteManufacturerByName(String name) {
        for (int i = 0; i < manufacturers.size(); i++) {
            if (manufacturers.get(i).getName().equalsIgnoreCase(name)) {
                manufacturers.remove(i);
                return true;
            }
        }
        return false;
    }

    public boolean deleteManufacturerById(int id) {
        for (int i = 0; i < manufacturers.size(); i++) {
            if (manufacturers.get(i).getID() == id) {
                manufacturers.remove(i);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Manufacturer> getManufacturers() {
        return manufacturers;
    }

}
