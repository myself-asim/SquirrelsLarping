package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import datatypes.DoublyLinkedList;
import models.ChatMessage;

public class DBConnection {

    private static final String URL =
        "jdbc:sqlserver://192.168.18.171:1433;" +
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

    public int getUserId(String username, String password) {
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
                if (rs.next()) {
                    return rs.getInt("USER_ID");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }

    public String getUsernameById(int userId) {
        String query = "SELECT USER_NAME FROM USERS WHERE USER_ID = ?";

        try (Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("USER_NAME");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return "Unknown";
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

    public static boolean saveMessage(int senderId, int roomId, String content, String messageType) {
        String query = """
            INSERT INTO MESSAGES
            (SENDER_ID, ROOM_ID, MESSAGE_CONTENT, MESSAGE_TYPE)
            VALUES (?, ?, ?, ?)
            """;

        try (Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, senderId);
            ps.setInt(2, roomId);
            ps.setString(3, content);
            ps.setString(4, messageType);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static DoublyLinkedList<ChatMessage> getMessagesForRoom(int roomId) {
        DoublyLinkedList<ChatMessage> messages = new DoublyLinkedList<ChatMessage>();

        String query = """
            SELECT M.SENDER_ID, U.USER_NAME, M.ROOM_ID, M.MESSAGE_CONTENT, M.MESSAGE_TYPE
            FROM MESSAGES M
            JOIN USERS U ON M.SENDER_ID = U.USER_ID
            WHERE M.ROOM_ID = ?
            ORDER BY M.SENT_AT ASC, M.MESSAGE_ID ASC
            """;

        try (Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, roomId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ChatMessage msg = new ChatMessage(
                        rs.getInt("SENDER_ID"),
                        rs.getString("USER_NAME"),
                        rs.getInt("ROOM_ID"),
                        rs.getString("MESSAGE_CONTENT"),
                        rs.getString("MESSAGE_TYPE")
                    );
                    messages.add(msg);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return messages;
    }

    /**
     * Makes sure default chatrooms exist so the app works on a fresh DB.
     */
    public static void ensureDefaultRooms() {
        String countQuery = "SELECT COUNT(*) AS TOTAL FROM CHATROOMS";
        String insertQuery = "INSERT INTO CHATROOMS (ROOM_NAME, ROOM_DESCRIPTION) VALUES (?, ?)";

        try (Connection conn = getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(countQuery)) {

            if (rs.next() && rs.getInt("TOTAL") > 0) {
                return;
            }

            try (PreparedStatement ps = conn.prepareStatement(insertQuery)) {
                addRoom(ps, "General", "General chat");
                addRoom(ps, "Programming", "Programming talk");
                addRoom(ps, "Gaming", "Gaming talk");
                addRoom(ps, "Only For Arch Users", "Arch Linux fans");
                addRoom(ps, "Announcements", "Important updates");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void addRoom(PreparedStatement ps, String name, String description) throws SQLException {
        ps.setString(1, name);
        ps.setString(2, description);
        ps.executeUpdate();
    }

    public static int getRoomIdByName(String roomName) {
        String query = "SELECT ROOM_ID FROM CHATROOMS WHERE ROOM_NAME = ?";

        try (Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, roomName);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("ROOM_ID");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }
}
