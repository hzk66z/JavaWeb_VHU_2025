package database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Product;

public class ProductDao {
	private final String jdbcURL = "jdbc:mysql://localhost:3306/mysql_database";
	private final String jdbcUsername = "root";
	private final String jdbcPassword = "";

	private static final String INSERT_PRODUCT_SQL = "INSERT INTO product (name, price) VALUES (?, ?)";
	private static final String SELECT_ALL_PRODUCTS = "SELECT * FROM product";
	private static final String DELETE_PRODUCT_SQL = "DELETE FROM product WHERE id = ?";

	public void insertProduct(Product product) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			try (Connection conn = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
					PreparedStatement stmt = conn.prepareStatement(INSERT_PRODUCT_SQL)) {

				stmt.setString(1, product.getName());
				stmt.setDouble(2, product.getPrice());
				stmt.executeUpdate();
				System.out.println("✅ Đã thêm sản phẩm: " + product.getName());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public List<Product> getAllProducts() {
		List<Product> products = new ArrayList<>();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			try (Connection conn = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
					PreparedStatement stmt = conn.prepareStatement(SELECT_ALL_PRODUCTS);
					ResultSet rs = stmt.executeQuery()) {

				while (rs.next()) {
					Product product = new Product();
					product.setId(rs.getInt("id"));
					product.setName(rs.getString("name"));
					product.setPrice(rs.getDouble("price"));
					products.add(product);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return products;
	}

	public void deleteProduct(int id) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			try (Connection conn = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
					PreparedStatement stmt = conn.prepareStatement(DELETE_PRODUCT_SQL)) {

				stmt.setInt(1, id);
				stmt.executeUpdate();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
