package controller;

import dao.*;
import model.*;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

public class BookingController {
    private RoomDAO roomDAO;
    private GuestDAO guestDAO;
    private BookingDAO bookingDAO;
    private HistoryDAO historyDAO;

    public BookingController() {
        this.roomDAO = new RoomDAO();
        this.guestDAO = new GuestDAO();
        this.bookingDAO = new BookingDAO();
        this.historyDAO = new HistoryDAO();
    }

    // Check-in process
    public String checkIn(String guestName, String phoneNumber, String email, 
                         int floor, int roomNum, String session) {
        try {
            // Get room
            Room room = roomDAO.getRoomByLocation(floor, roomNum);
            if (room == null) {
                return "❌ Room not found!";
            }

            // Check availability
            if (!bookingDAO.isRoomAvailable(room.getRoomId(), session)) {
                return "❌ Room already booked for this session!";
            }

            // Create guest
            String guestId = GuestDAO.generateGuestId();
            Guest guest = new Guest(guestId, guestName, phoneNumber, email);
            
            if (!guestDAO.addGuest(guest)) {
                return "❌ Failed to add guest!";
            }

            // Create booking
            Booking booking = new Booking();
            booking.setGuestId(guestId);
            booking.setRoomId(room.getRoomId());
            booking.setSession(session);
            booking.setCheckInDate(Date.valueOf(LocalDate.now()));
            booking.setTotalAmount(room.getPricePerNight());
            booking.setBookingStatus("Active");

            if (!bookingDAO.createBooking(booking)) {
                return "❌ Failed to create booking!";
            }

            // Add to history
            String roomInfo = "F" + floor + "R" + roomNum;
            String description = "✅ Check-In: " + guestName + " (" + guestId + ") to " + 
                               roomInfo + " (" + session + ")";
            BookingHistory history = new BookingHistory("Check-In", guestName, guestId, 
                                                       roomInfo, session, description);
            historyDAO.addHistory(history);

            return "✅ Booking successful!\nGuest ID: " + guestId + "\nRoom: " + roomInfo + 
                   "\nSession: " + session + "\nTotal: $" + room.getPricePerNight();

        } catch (Exception e) {
            return "❌ Error: " + e.getMessage();
        }
    }

    // Check-out process
    public String checkOut(String guestId) {
        try {
            // Get guest bookings
            List<Booking> bookings = bookingDAO.getBookingsByGuestId(guestId);
            
            if (bookings.isEmpty()) {
                return "❌ No active booking found for this Guest ID!";
            }

            Guest guest = guestDAO.getGuestById(guestId);
            if (guest == null) {
                return "❌ Guest not found!";
            }

            // Check out
            if (!bookingDAO.checkOutBooking(guestId)) {
                return "❌ Failed to check out!";
            }

            // Add to history
            StringBuilder historyDesc = new StringBuilder();
            for (Booking booking : bookings) {
                String roomInfo = "F" + booking.getFloorNumber() + "R" + booking.getRoomNumber();
                historyDesc.append("❌ Check-Out: ").append(guest.getGuestName())
                          .append(" (").append(guestId).append(") from ")
                          .append(roomInfo).append(" (").append(booking.getSession()).append(")\n");
                
                BookingHistory history = new BookingHistory("Check-Out", guest.getGuestName(), 
                                                           guestId, roomInfo, booking.getSession(), 
                                                           historyDesc.toString().trim());
                historyDAO.addHistory(history);
            }

            return "✅ Checked out successfully!\nGuest: " + guest.getGuestName() + 
                   "\nRooms released: " + bookings.size();

        } catch (Exception e) {
            return "❌ Error: " + e.getMessage();
        }
    }

    // Reboot session
    public String rebootSession(String session) {
        try {
            if (bookingDAO.rebootSession(session)) {
                String description = "🔁 Rebooted all bookings for " + session + " session";
                BookingHistory history = new BookingHistory("Reboot", null, null, 
                                                           null, session, description);
                historyDAO.addHistory(history);
                return "✅ Session '" + session + "' has been reset!";
            } else {
                return "❌ Failed to reboot session!";
            }
        } catch (Exception e) {
            return "❌ Error: " + e.getMessage();
        }
    }

    // Get all rooms
    public List<Room> getAllRooms() {
        return roomDAO.getAllRooms();
    }

    // Get all bookings
    public List<Booking> getAllBookings() {
        return bookingDAO.getAllBookings();
    }

    // Get bookings by session
    public List<Booking> getBookingsBySession(String session) {
        return bookingDAO.getBookingsBySession(session);
    }

    // Get all history
    public List<BookingHistory> getAllHistory() {
        return historyDAO.getAllHistory();
    }

    // Check if room is available
    public boolean isRoomAvailable(int floor, int roomNum, String session) {
        Room room = roomDAO.getRoomByLocation(floor, roomNum);
        if (room == null) return false;
        return bookingDAO.isRoomAvailable(room.getRoomId(), session);
    }
}
