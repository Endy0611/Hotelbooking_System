package dao;

import model.Booking;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {
    private Connection connection;

    public BookingDAO() {
        this.connection = DatabaseConnection.getConnection();
    }

    // Create new booking
    public boolean createBooking(Booking booking) {
        String query = "INSERT INTO bookings (guest_id, room_id, session, check_in_date, total_amount, booking_status) " +
                      "VALUES (?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement pstmt = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, booking.getGuestId());
            pstmt.setInt(2, booking.getRoomId());
            pstmt.setString(3, booking.getSession());
            pstmt.setDate(4, booking.getCheckInDate());
            pstmt.setDouble(5, booking.getTotalAmount());
            pstmt.setString(6, booking.getBookingStatus());
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows > 0) {
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    booking.setBookingId(rs.getInt(1));
                }
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Error creating booking: " + e.getMessage());
        }
        
        return false;
    }

    // Check if room is available for a session
    public boolean isRoomAvailable(int roomId, String session) {
        String query = "SELECT COUNT(*) FROM bookings " +
                      "WHERE room_id = ? AND session = ? AND booking_status = 'Active'";
        
        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setInt(1, roomId);
            pstmt.setString(2, session);
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) == 0;
            }
        } catch (SQLException e) {
            System.err.println("Error checking availability: " + e.getMessage());
        }
        
        return false;
    }

    // Get all bookings
    public List<Booking> getAllBookings() {
        List<Booking> bookings = new ArrayList<>();
        String query = "SELECT b.*, g.guest_name, r.floor_number, r.room_number " +
                      "FROM bookings b " +
                      "JOIN guests g ON b.guest_id = g.guest_id " +
                      "JOIN rooms r ON b.room_id = r.room_id " +
                      "WHERE b.booking_status = 'Active' " +
                      "ORDER BY b.created_at DESC";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                Booking booking = new Booking();
                booking.setBookingId(rs.getInt("booking_id"));
                booking.setGuestId(rs.getString("guest_id"));
                booking.setRoomId(rs.getInt("room_id"));
                booking.setSession(rs.getString("session"));
                booking.setCheckInDate(rs.getDate("check_in_date"));
                booking.setCheckOutDate(rs.getDate("check_out_date"));
                booking.setTotalAmount(rs.getDouble("total_amount"));
                booking.setBookingStatus(rs.getString("booking_status"));
                booking.setCreatedAt(rs.getTimestamp("created_at"));
                booking.setGuestName(rs.getString("guest_name"));
                booking.setFloorNumber(rs.getInt("floor_number"));
                booking.setRoomNumber(rs.getInt("room_number"));
                bookings.add(booking);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching bookings: " + e.getMessage());
        }
        
        return bookings;
    }

    // Get bookings by guest ID
    public List<Booking> getBookingsByGuestId(String guestId) {
        List<Booking> bookings = new ArrayList<>();
        String query = "SELECT b.*, r.floor_number, r.room_number " +
                      "FROM bookings b " +
                      "JOIN rooms r ON b.room_id = r.room_id " +
                      "WHERE b.guest_id = ? AND b.booking_status = 'Active' " +
                      "ORDER BY b.created_at DESC";
        
        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, guestId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Booking booking = new Booking();
                booking.setBookingId(rs.getInt("booking_id"));
                booking.setGuestId(rs.getString("guest_id"));
                booking.setRoomId(rs.getInt("room_id"));
                booking.setSession(rs.getString("session"));
                booking.setCheckInDate(rs.getDate("check_in_date"));
                booking.setCheckOutDate(rs.getDate("check_out_date"));
                booking.setTotalAmount(rs.getDouble("total_amount"));
                booking.setBookingStatus(rs.getString("booking_status"));
                booking.setCreatedAt(rs.getTimestamp("created_at"));
                booking.setFloorNumber(rs.getInt("floor_number"));
                booking.setRoomNumber(rs.getInt("room_number"));
                bookings.add(booking);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching bookings: " + e.getMessage());
        }
        
        return bookings;
    }

    // Check out booking
    public boolean checkOutBooking(String guestId) {
        String query = "UPDATE bookings SET booking_status = 'Checked Out', check_out_date = CURRENT_DATE " +
                      "WHERE guest_id = ? AND booking_status = 'Active'";
        
        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, guestId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error checking out: " + e.getMessage());
            return false;
        }
    }

    // Get bookings by session
    public List<Booking> getBookingsBySession(String session) {
        List<Booking> bookings = new ArrayList<>();
        String query = "SELECT b.*, g.guest_name, r.floor_number, r.room_number " +
                      "FROM bookings b " +
                      "JOIN guests g ON b.guest_id = g.guest_id " +
                      "JOIN rooms r ON b.room_id = r.room_id " +
                      "WHERE b.session = ? AND b.booking_status = 'Active'";
        
        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, session);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Booking booking = new Booking();
                booking.setBookingId(rs.getInt("booking_id"));
                booking.setGuestId(rs.getString("guest_id"));
                booking.setRoomId(rs.getInt("room_id"));
                booking.setSession(rs.getString("session"));
                booking.setCheckInDate(rs.getDate("check_in_date"));
                booking.setTotalAmount(rs.getDouble("total_amount"));
                booking.setBookingStatus(rs.getString("booking_status"));
                booking.setGuestName(rs.getString("guest_name"));
                booking.setFloorNumber(rs.getInt("floor_number"));
                booking.setRoomNumber(rs.getInt("room_number"));
                bookings.add(booking);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching bookings by session: " + e.getMessage());
        }
        
        return bookings;
    }

    // Reboot session - cancel all bookings for a session
    public boolean rebootSession(String session) {
        String query = "UPDATE bookings SET booking_status = 'Cancelled' " +
                      "WHERE session = ? AND booking_status = 'Active'";
        
        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, session);
            return pstmt.executeUpdate() >= 0;
        } catch (SQLException e) {
            System.err.println("Error rebooting session: " + e.getMessage());
            return false;
        }
    }
}
