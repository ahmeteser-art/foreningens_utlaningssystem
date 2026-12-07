package model;
//materiel
public class Equipment {

    private String name;
    private String category;
    private boolean available;

    public Equipment(String name, String category) {
        this.name = name;
        this.category = category;
        this.available = true;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public void lend() {//anropas ska materielen inte längre vara tillgänglig.
      available = false;
    }

    public void returnItem() {//anropas ska materielen bli tillgänglig igen.
        available = true;
    }

    public boolean isAvailable() {
        return available;
    }

    public String getDescription() {
        return "Equipment Name: " + name + ", Category: " + category + ", Available: " + available;
    }

}
