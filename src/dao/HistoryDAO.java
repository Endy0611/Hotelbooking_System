package dao;

import model.BookingHistory;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HistoryDAO {
    private Connection connection;

    public HistoryDAO() {
        this.connection = DatabaseConnection.getConnection();
    }

    // Add history record
    public boolean addHistory(BookingHistory history) {
        String query = "INSERT INTO booking_history (action_type, guest_name, guest_id, room_info, session, description) " +
                      "VALUES (?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, history.getActionType());
            pstmt.setString(2, history.getGuestName());
            pstmt.setString(3, history.getGuestId());
            pstmt.setString(4, history.getRoomInfo());
            pstmt.setString(5, history.getSession());
            pstmt.setString(6, history.getDescription());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error adding history: " + e.getMessage());
            return false;
        }
    }

    // Get all history
    public List<BookingHistory> getAllHistory() {
        List<BookingHistory> historyList = new ArrayList<>();
        String query = "SELECT * FROM booking_history ORDER BY action_time DESC";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                BookingHistory history = new BookingHistory();
                history.setHistoryId(rs.getInt("history_id"));
                history.setActionType(rs.getString("action_type"));
                history.setGuestName(rs.getString("guest_name"));
                history.setGuestId(rs.getString("guest_id"));
                history.setRoomInfo(rs.getString("room_info"));
                history.setSession(rs.getString("session"));
                history.setActionTime(rs.getTimestamp("action_time"));
                history.setDescription(rs.getString("description"));
                historyList.add(history);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching history: " + e.getMessage());
        }
        
        return historyList;
    }

    // Get history by guest ID
    public List<BookingHistory> getHistoryByGuestId(String guestId) {
        List<BookingHistory> historyList = new ArrayList<>();
        String query = "SELECT * FROM booking_history WHERE guest_id = ? ORDER BY action_time DESC";
        
        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, guestId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                BookingHistory history = new BookingHistory();
                history.setHistoryId(rs.getInt("history_id"));
                history.setActionType(rs.getString("action_type"));
                history.setGuestName(rs.getString("guest_name"));
                history.setGuestId(rs.getString("guest_id"));
                history.setRoomInfo(rs.getString("room_info"));
                history.setSession(rs.getString("session"));
                history.setActionTime(rs.getTimestamp("action_time"));
                history.setDescription(rs.getString("description"));
                historyList.add(history);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching history: " + e.getMessage());
        }
        
        return historyList;
    }

    // Get history by action type
    public List<BookingHistory> getHistoryByActionType(String actionType) {
        List<BookingHistory> historyList = new ArrayList<>();
        String query = "SELECT * FROM booking_history WHERE action_type = ? ORDER BY action_time DESC";
        
        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, actionType);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                BookingHistory history = new BookingHistory();
                history.setHistoryId(rs.getInt("history_id"));
                history.setActionType(rs.getString("action_type"));
                history.setGuestName(rs.getString("guest_name"));
                history.setGuestId(rs.getString("guest_id"));
                history.setRoomInfo(rs.getString("room_info"));
                history.setSession(rs.getString("session"));
                history.setActionTime(rs.getTimestamp("action_time"));
                history.setDescription(rs.getString("description"));
                historyList.add(history);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching history: " + e.getMessage());
        }
        
        return historyList;
    }

    // Clear all history
    public boolean clearHistory() {
        String query = "DELETE FROM booking_history";
        
        try (Statement stmt = connection.createStatement()) {
            stmt.executeUpdate(query);
            return true;
        } catch (SQLException e) {
            System.err.println("Error clearing history: " + e.getMessage());
            return false;
        }
    }
}
