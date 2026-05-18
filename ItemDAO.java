import java.sql.*;
import java.util.Scanner;

public class ItemDAO {

    Connection conn = DBConnection.getConnection();

    public void addItem(Item item) {

        String query = "INSERT INTO items(item_name, category, description, status, contact) VALUES (?, ?, ?, ?, ?)";

        try {
            PreparedStatement pst = conn.prepareStatement(query);

            pst.setString(1, item.getItemName());
            pst.setString(2, item.getCategory());
            pst.setString(3, item.getDescription());
            pst.setString(4, item.getStatus());
            pst.setString(5, item.getContact());

            pst.executeUpdate();

            System.out.println("Item Added Successfully");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void viewItems() {

        String query = "SELECT * FROM items";

        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {

                System.out.println("------------------------");
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Item: " + rs.getString("item_name"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Description: " + rs.getString("description"));
                System.out.println("Status: " + rs.getString("status"));
                System.out.println("Contact: " + rs.getString("contact"));
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void searchItem(String keyword) {

    String query = "SELECT * FROM items WHERE item_name LIKE ?";

    try {

        PreparedStatement pst = conn.prepareStatement(query);

        pst.setString(1, "%" + keyword + "%");

        ResultSet rs = pst.executeQuery();

        while (rs.next()) {

            System.out.println("------------------------");
            System.out.println("ID: " + rs.getInt("id"));
            System.out.println("Item: " + rs.getString("item_name"));
            System.out.println("Category: " + rs.getString("category"));
            System.out.println("Description: " + rs.getString("description"));
            System.out.println("Status: " + rs.getString("status"));
            System.out.println("Contact: " + rs.getString("contact"));
        }

    } catch (Exception e) {

        System.out.println(e);
    }

    
}

    public void deleteItem(int id) {

    String query = "DELETE FROM items WHERE id = ?";

    try {

        PreparedStatement pst = conn.prepareStatement(query);

        pst.setInt(1, id);

        int rows = pst.executeUpdate();

        if (rows > 0) {
            System.out.println("Item Deleted Successfully");
        } else {
            System.out.println("Item Not Found");
        }

    } catch (Exception e) {

        System.out.println(e);
    }
}

    public void markReturned(int id) {

    String query = "UPDATE items SET status = 'Returned' WHERE id = ?";

    try {

        PreparedStatement pst = conn.prepareStatement(query);

        pst.setInt(1, id);

        int rows = pst.executeUpdate();

        if (rows > 0) {
            System.out.println("Item Marked as Returned");
        } else {
            System.out.println("Item Not Found");
        }

    } catch (Exception e) {

        System.out.println(e);
    }
}

}