package ibardo77;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {

    public DatabaseConnection() {
		super();
	}

	private static final String URL = "jdbc:mysql://localhost:3306/mydb"; // Veritabanı URL'sini ayarlayın
    private static final String USER = "root"; // Veritabanı kullanıcı adını ayarlayın
    private static final String PASSWORD = "ibardo77"; // Veritabanı şifresini ayarlayın

    // Veritabanına bağlanmak için bir bağlantı metodu oluşturun
    public static Connection connect() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return conn;
    }

    // Veritabanındaki tarifleri getiren bir metod oluşturun
    public ResultSet getAllRecipes() {
        Connection conn = connect();
        ResultSet resultSet = null;
        try {
            Statement stmt = conn.createStatement();
            String query = "SELECT t.tarif_adi, t.hazirlama_suresi, t.kategori, SUM(m.birim_fiyat * tm.malzeme_miktar) AS Maliyet " +
                           "FROM tarifler t " +
                           "JOIN tarifmalzeme tm ON t.tarif_id = tm.tarif_id " +
                           "JOIN malzemeler m ON tm.malzeme_id = m.malzeme_id " +
                           "GROUP BY t.tarif_id, t.tarif_adi, t.hazirlama_suresi, t.kategori";
            resultSet = stmt.executeQuery(query);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultSet;
    }
    
    
    
    
    

    public ResultSet executeQuery(String query) {
        // Veritabanı bağlantısını sağlayın ve sorguyu yürütün
        try {
            Connection conn = this.connect(); // Veritabanı bağlantısı alın
            Statement stmt = conn.createStatement();
            return stmt.executeQuery(query);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

	public ResultSet searchRecipes(String searchText) {
		// TODO Auto-generated method stub
		return null;
	}



}
