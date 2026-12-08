
package database;

import java.sql.*;

public class DBConnection {

    private static final String URL =
        "jdbc:sqlserver://192.168.1.115:1433;" +
        "databaseName=LarpingSqurriels;" +
        "encrypt=true;" +
        "trustServerCertificate=true;";

    private static final String USER = "sa";
    private static final String PASSWORD =
        System.getenv("SQLSERVER_PASSWORD");

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public boolean registerUser(String username, String email, String password) {
        String query = """
            INSERT INTO USERS (USER_NAME, EMAIL, PASSWORD_HASH)
            VALUES (?, ?, ?)
            """;

        try (Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, username);
            ps.setString(2, email);
            ps.setString(3, password);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean loginUser(String username, String password) {
        String query = """
            SELECT USER_ID FROM USERS
            WHERE USER_NAME = ?
            AND PASSWORD_HASH = ?
            """;

        try (Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void showUsers() {

        String query = "SELECT USER_ID, USER_NAME, EMAIL FROM USERS";

        try (Connection conn = getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                System.out.println(
                    rs.getInt("USER_ID") + " | " +
                    rs.getString("USER_NAME") + " | " +
                    rs.getString("EMAIL")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
