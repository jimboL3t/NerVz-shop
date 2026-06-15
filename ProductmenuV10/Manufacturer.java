package ProductmenuV10;

public class Manufacturer {
    private int ID;
    private String name;
    private String email;

    Manufacturer(int ID, String name, String email) {
        this.ID = ID;
        this.name = name;
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public int getID() {
        return ID;
    }

    public String getName() {
        return name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setID(int iD) {
        ID = iD;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Manufacturer [ID=" + ID + ", name=" + name + ", email=" + email + "]";
    }

}
