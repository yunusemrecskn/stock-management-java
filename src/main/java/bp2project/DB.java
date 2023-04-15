package bp2project;

import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class DB {

    private final String DBName = "BP2ProjectDB";
    private final String host = "localhost";
    private final int port = 3306;
    public final String url = "jdbc:mysql://" + host + ":" + port + "/" + DBName;

    private Connection con = null;


    void connectDB() {
        // Amaç : Database'i bağlamak
        try {
            String username = "root";
            String password = "YOUR_DB_PASSWORD";
            con = DriverManager.getConnection(url, username, password);
            // System.out.println("Database connected!");
        } catch (SQLException e) {
            System.out.println("Database connection error! " + e);
        }
    }

    void addUser(String username, String password, String name,
                 String surname, String gender, String email) { // DB ye kullanıcı ekliyorum
        connectDB();
        String query = "INSERT INTO Users (Username, Password, Name, Surname, Gender, Email) VALUES " +
                "(?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, name);
            ps.setString(4, surname);
            ps.setString(5, gender);
            ps.setString(6, email);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace(); //hatayı bulmayı sağlar
        }
    }

    boolean login(String username, String password) {
        connectDB();

        boolean b = false;
        String query = "SELECT * FROM Users WHERE Username = ? AND Password = ?";
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                b = true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return b;
    }

    boolean addProduct(Product product, String Username) {
        connectDB();
        boolean b = false;
        String query = "INSERT INTO IncomeExpenseTable (Username,ProductCode, Category, ProductName, Amount, Unit, BuyingPrice, KDVRate, TotalPrice) VALUES " +
                "(?,?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, Username);
            ps.setInt(2, product.getId());
            String category = product.getCategory().toString();
            if (category.equals("INCOME")) {
                ps.setString(3, "GELİR");
            } else {
                ps.setString(3, "GİDER");
            }
            ps.setString(4, product.getName());
            ps.setInt(5, product.getAmount());
            ps.setString(6, product.getUnit());
            ps.setFloat(7, product.getSellingPrice());
            ps.setFloat(8, product.getKDVRate());
            ps.setDouble(9, product.getTotalPrice());
            ps.executeUpdate();
            b = true;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return b;
    }

    boolean deleteProduct(String rowCode, String username) {
        connectDB();

        boolean b = false;
        String query = "DELETE FROM IncomeExpenseTable WHERE ProductCode = ? AND Username = ?";
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, rowCode);
            ps.setString(2, username);
            int check = ps.executeUpdate();
            b = (check > 0);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return b;
    }

    int getNewProductCode() {
        connectDB();
        // get the biggest product code
        String query = "SELECT ProductCode FROM IncomeExpenseTable ORDER BY ProductCode DESC LIMIT 1";
        int newProductCode = 0;
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                newProductCode = rs.getInt("ProductCode");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return newProductCode + 1;
    }

    String getProductName(String code, String username) {
        connectDB();

        String query = "SELECT ProductName FROM IncomeExpenseTable WHERE ProductCode = ? AND Username = ?";
        String productName = "";
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, code);
            ps.setString(2, username);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                productName = rs.getString("ProductName");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return productName;
    }

    void updateStock(String code, String username, int amount) {
        connectDB();

        String query = "UPDATE IncomeExpenseTable SET Amount = ? WHERE ProductCode = ? AND Username = ?";
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, amount);
            ps.setString(2, code);
            ps.setString(3, username);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    int getAmountOfProduct(String code, String username) {
        connectDB();

        String query = "SELECT Amount FROM IncomeExpenseTable WHERE ProductCode = ? AND Username = ?";
        int amount = 0;
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, code);
            ps.setString(2, username);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                amount = rs.getInt("Amount");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return amount;
    }

    void productsToTable(DefaultTableModel model, String username) {
        connectDB();
        model.setRowCount(0);
        String query = "SELECT * FROM IncomeExpenseTable WHERE Username = ?";

        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("ProductCode");
                String category = rs.getString("Category");
                String name = rs.getString("ProductName");
                int amount = rs.getInt("Amount");
                String unit = rs.getString("Unit");
                float sellingPrice = rs.getFloat("BuyingPrice");
                float KDVRate = rs.getFloat("KDVRate");
                float totalPrice = rs.getFloat("TotalPrice");
                model.addRow(new Object[]{id, category, name, amount, unit, sellingPrice, KDVRate, totalPrice});
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
