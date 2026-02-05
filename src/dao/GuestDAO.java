package dao;

import model.Guest;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GuestDAO {
    private Connection connection;
    private static int guestCounter = 1;

    public GuestDAO() {
        this.connection = DatabaseConnection.getConnection();
        initializeCounter();
    }

    // Initialize counter from database
    private void initializeCounter() {
        String query = "SELECT guest_id FROM guests ORDER BY guest_id DESC LIMIT 1";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            if (rs.next()) {
                String lastId = rs.getString("guest_id");
                guestCounter = Integer.parseInt(lastId.substring(3)) + 1;
            }
        } catch (SQLException e) {
            System.err.println("Error initializing counter: " + e.getMessage());
        }
    }

    // Generate new guest ID
    public static String generateGuestId() {
        return String.format("CUS%03d", guestCounter++);
    }

    // Add new guest
    public boolean addGuest(Guest guest) {
        String query = "INSERT INTO guests (guest_id, guest_name, phone_number, email) VALUES (?, ?, ?, ?)";
        
        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, guest.getGuestId());
            pstmt.setString(2, guest.getGuestName());
            pstmt.setString(3, guest.getPhoneNumber());
            pstmt.setString(4, guest.getEmail());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error adding guest: " + e.getMessage());
            return false;
        }
    }

    // Get guest by ID
    public Guest getGuestById(String guestId) {
        String query = "SELECT * FROM guests WHERE guest_id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, guestId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Guest guest = new Guest();
                guest.setGuestId(rs.getString("guest_id"));
                guest.setGuestName(rs.getString("guest_name"));
                guest.setPhoneNumber(rs.getString("phone_number"));
                guest.setEmail(rs.getString("email"));
                guest.setCreatedAt(rs.getTimestamp("created_at"));
                return guest;
            }
        } catch (SQLException e) {
            System.err.println("Error fetching guest: " + e.getMessage());
        }
        
        return null;
    }

    // Get all guests
    public List<Guest> getAllGuests() {
        List<Guest> guests = new ArrayList<>();
        String query = "SELECT * FROM guests ORDER BY created_at DESC";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                Guest guest = new Guest();
                guest.setGuestId(rs.getString("guest_id"));
                guest.setGuestName(rs.getString("guest_name"));
                guest.setPhoneNumber(rs.getString("phone_number"));
                guest.setEmail(rs.getString("email"));
                guest.setCreatedAt(rs.getTimestamp("created_at"));
                guests.add(guest);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching guests: " + e.getMessage());
        }
        
        return guests;
    }

    // Update guest information
    public boolean updateGuest(Guest guest) {
        String query = "UPDATE guests SET guest_name = ?, phone_number = ?, email = ? WHERE guest_id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, guest.getGuestName());
            pstmt.setString(2, guest.getPhoneNumber());
            pstmt.setString(3, guest.getEmail());
            pstmt.setString(4, guest.getGuestId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating guest: " + e.getMessage());
            return false;
        }
    }

    // Delete guest
    public boolean deleteGuest(String guestId) {
        String query = "DELETE FROM guests WHERE guest_id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, guestId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting guest: " + e.getMessage());
            return false;
        }
    }
}
