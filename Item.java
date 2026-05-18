public class Item {

    int id;
    String itemName;
    String category;
    String description;
    String status;
    String contact;

    public Item(String itemName, String category,
                String description, String status,
                String contact) {

        this.itemName = itemName;
        this.category = category;
        this.description = description;
        this.status = status;
        this.contact = contact;
    }

    public String getItemName() {
        return itemName;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public String getContact() {
        return contact;
    }
}