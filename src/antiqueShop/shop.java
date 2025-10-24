/**
MSV: B23DCCN158
Họ và tên: Phạm Gia Thế Định
Bài tập: antiqueShop
**/

package antiqueShop;
        
import java.util.ArrayList;
import java.util.List;

abstract class Item {
    protected int id;
    protected String name;
    protected double price;

    public Item(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() { return id; }
    public String getName() { return name; }

    public abstract void displayInfo();
}

class Vase extends Item {
    private String material;

    public Vase(int id, String name, double price, String material) {
        super(id, name, price);
        this.material = material;
    }

    @Override
    public void displayInfo() {
        System.out.println("[Vase] ID: " + id + ", Name: " + name +
                           ", Price: $" + price + ", Material: " + material);
    }
}

class Statue extends Item {
    private double weight;

    public Statue(int id, String name, double price, double weight) {
        super(id, name, price);
        this.weight = weight;
    }

    @Override
    public void displayInfo() {
        System.out.println("[Statue] ID: " + id + ", Name: " + name +
                           ", Price: $" + price + ", Weight: " + weight + "kg");
    }
}

class Painting extends Item {
    private String style;

    public Painting(int id, String name, double price, String style) {
        super(id, name, price);
        this.style = style;
    }

    @Override
    public void displayInfo() {
        System.out.println("[Painting] ID: " + id + ", Name: " + name +
                           ", Price: $" + price + ", Style: " + style);
    }
}

class Shop {
    private List<Item> inventory = new ArrayList<>();

    public void addItem(Item item) {
        inventory.add(item);
    }

    public void displayItems() {
        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty!");
        } else {
            for (Item item : inventory) {
                item.displayInfo(); // đa hình
            }
        }
    }

    public Item searchItem(String keyword) {
        for (Item item : inventory) {
            if (item.getName().equalsIgnoreCase(keyword) ||
                String.valueOf(item.getId()).equals(keyword)) {
                return item;
            }
        }
        return null;
    }
}
