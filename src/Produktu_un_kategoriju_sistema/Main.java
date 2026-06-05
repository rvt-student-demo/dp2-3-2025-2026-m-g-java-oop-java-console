import java.sql.*;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        DatabaseConnection.initializeDatabase();

        while (true) {
            System.out.println("Izvēlieties darbību:");
            System.out.println("1. Pievienot kategoriju");
            System.out.println("2. Pievienot produktu");
            System.out.println("3. Skatīt produktus");
            System.out.println("4. Iziet");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Patērē jauno rindu

            switch (choice) {
                case 1:
                    addCategory();
                    break;
                case 2:
                    addProduct();
                    break;
                case 3:
                    viewProducts();
                    break;
                case 4:
                    System.out.println("Iziet no programmas.");
                    return;
                default:
                    System.out.println("Nederīga izvēle, mēģiniet vēlreiz.");
            }
        }
    }

    private static void addCategory() {
        System.out.print("Ievadiet jaunas kategorijas nosaukumu: ");
        String name = scanner.nextLine();

        if (name.isEmpty()) {
            System.out.println("Kļūda; Kategorijas nosaukums nevar būt tukšs.");
            return;
        }

        String sql = "INSERT INTO categories (name) VALUES (?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.executeUpdate();
            System.out.println("Kategorija veiksmīgi pievienota.");
        } catch (SQLException e) {
            System.out.println("Kļūda pievienojot kategoriju: " + e.getMessage());
        }
    }

    private static void addProduct() {
        System.out.print("Ievadiet produkta nosaukumu: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Kļūda; Produkta nosaukums nevar būt tukšs.");
            return;
        }

        System.out.print("Ievadiet produkta cenu: ");
        double price;
        try {
            price = Double.parseDouble(scanner.nextLine());
            if (price <= 0) {
                System.out.println("Kļūda; Cena jābūt pozitīvai.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Kļūda; Lūdzu, ievadiet derīgu cenu.");
            return;
        }

        showCategories();
        System.out.print("Ievadiet kategorijas ID: ");
        int categoryId;
        try {
            categoryId = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Kļūda; Lūdzu, ievadiet derīgu kategorijas ID.");
            return;
        }

        String sql = "INSERT INTO products (name, price, category_id) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setDouble(2, price);
            pstmt.setInt(3, categoryId);
            pstmt.executeUpdate();
            System.out.println("Produkts veiksmīgi pievienots.");

        } catch (SQLException e) {
            System.out.println("Kļūda pievienojot produktu: " + e.getMessage());
        }
    }

    private static void showCategories() {
        String sql = "SELECT * FROM categories";
        System.out.println("\n--- REĢISTRĒTĀS KATEGORIJAS ---");

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            boolean hasDatas = false;
            while (rs.next()) {
                hasDatas = true;
                System.out.println("ID: " + rs.getInt("id") + ", Nosaukums: " + rs.getString("name"));
            }
            if (!hasDatas) {
                System.out.println("Nav reģistrētu kategoriju.");
            }
        } catch (SQLException e) {
            System.out.println("Kļūda iegūstot kategorijas: " + e.getMessage());
        }
    }

    private static void viewProducts() {
        String sql = "SELECT p.id, p.name, p.price, c.name AS category_name " +
                     "FROM products p LEFT JOIN categories c ON p.category_id = c.id";

        System.out.println("\n--- REĢISTRĒTIE PRODUKTI ---");

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            boolean hasDatas = false;
            while (rs.next()) {
                hasDatas = true;
                System.out.println("ID: " + rs.getInt("id") +
                                   ", Nosaukums: " + rs.getString("name") +
                                   ", Cena: " + rs.getDouble("price") +
                                   ", Kategorija: " + rs.getString("category_name"));
            }
            if (!hasDatas) {
                System.out.println("Nav reģistrētu produktu.");
            }
        } catch (SQLException e) {
            System.out.println("Kļūda iegūstot produktus: " + e.getMessage());
        }
    }

    private static void searchProducts() {
        System.out.print("Ievadiet meklējamās kategorijas ID vai nosaukumu: ");
        String input = scanner.nextLine().trim();

        if (input.isEmpty()) {
            System.out.println("Kļūda; Lūdzu, ievadiet kategorijas ID vai nosaukumu.");
            return;
        }

        String sql = "SELECT p.id, p.name, p.price, c.name AS category_name " +
                     "FROM products p LEFT JOIN categories c ON p.category_id = c.id " +
                     "WHERE c.id = ? OR c.name LIKE ?";

        System.out.print("\n--- MEKLĒŠANAS REZULTĀTI ---\n");
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            try {
                int categoryId = Integer.parseInt(input);
                pstmt.setInt(1, categoryId);
                pstmt.setString(2, "%" + input + "%");
            } catch (NumberFormatException e) {
                pstmt.setInt(1, -1); // Nedefinēts ID
                pstmt.setString(2, "%" + input + "%");
            }

            try (ResultSet rs = pstmt.executeQuery()) {
                boolean hasDatas = false;
                while (rs.next()) {
                    hasDatas = true;
                    System.out.println("ID: " + rs.getInt("id") +
                                       ", Nosaukums: " + rs.getString("name") +
                                       ", Cena: " + rs.getDouble("price") +
                                       ", Kategorija: " + rs.getString("category_name"));
                }
                if (!hasDatas) {
                    System.out.println("Nav atrastu produktu.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Kļūda meklējot produktus: " + e.getMessage());
        }
    }
}