# 🏗️ PROJECT ARCHITECTURE

## MVC Pattern Implementation

```
┌─────────────────────────────────────────────────────────────┐
│                        VIEW LAYER                            │
│  (Swing GUI - User Interface)                               │
├─────────────────────────────────────────────────────────────┤
│  MainFrame.java          → Main application window           │
│  ├─ CheckInPanel.java    → Guest check-in form              │
│  ├─ CheckOutPanel.java   → Guest check-out interface        │
│  ├─ DisplayHallPanel.java→ Room availability display        │
│  └─ HistoryPanel.java    → Booking history viewer           │
└─────────────────────────────────────────────────────────────┘
                              ↕️
┌─────────────────────────────────────────────────────────────┐
│                     CONTROLLER LAYER                         │
│  (Business Logic)                                           │
├─────────────────────────────────────────────────────────────┤
│  BookingController.java                                     │
│  ├─ checkIn()         → Process guest check-in              │
│  ├─ checkOut()        → Process guest check-out             │
│  ├─ rebootSession()   → Reset session bookings              │
│  ├─ getAllBookings()  → Retrieve all bookings               │
│  └─ isRoomAvailable() → Check room availability             │
└─────────────────────────────────────────────────────────────┘
                              ↕️
┌─────────────────────────────────────────────────────────────┐
│                       DAO LAYER                              │
│  (Data Access Objects - Database Operations)                │
├─────────────────────────────────────────────────────────────┤
│  DatabaseConnection.java → MySQL connection manager          │
│  RoomDAO.java           → Room CRUD operations              │
│  GuestDAO.java          → Guest CRUD operations             │
│  BookingDAO.java        → Booking CRUD operations           │
│  HistoryDAO.java        → History logging operations        │
└─────────────────────────────────────────────────────────────┘
                              ↕️
┌─────────────────────────────────────────────────────────────┐
│                       MODEL LAYER                            │
│  (Data Models - POJOs)                                      │
├─────────────────────────────────────────────────────────────┤
│  Guest.java             → Guest entity                       │
│  Room.java              → Room entity                        │
│  Booking.java           → Booking entity                     │
│  BookingHistory.java    → History entity                     │
└─────────────────────────────────────────────────────────────┘
                              ↕️
┌─────────────────────────────────────────────────────────────┐
│                      DATABASE LAYER                          │
│  (MySQL Database)                                           │
├─────────────────────────────────────────────────────────────┤
│  📊 guests              → Guest information                  │
│  📊 rooms               → Room details                       │
│  📊 bookings            → Booking records                    │
│  📊 booking_history     → Activity logs                      │
└─────────────────────────────────────────────────────────────┘
```

## Data Flow Example: Check-In Process

```
1. USER ACTION:
   User fills check-in form → Clicks "Check In" button
   
2. VIEW LAYER:
   CheckInPanel.java
   └─ Validates input
   └─ Calls controller.checkIn(name, phone, email, floor, room, session)
   
3. CONTROLLER LAYER:
   BookingController.java
   └─ Gets room from RoomDAO
   └─ Checks availability via BookingDAO
   └─ Generates guest ID
   └─ Creates Guest object
   └─ Calls GuestDAO.addGuest()
   └─ Creates Booking object
   └─ Calls BookingDAO.createBooking()
   └─ Creates History object
   └─ Calls HistoryDAO.addHistory()
   └─ Returns success/error message
   
4. DAO LAYER:
   GuestDAO.java → INSERT INTO guests ...
   BookingDAO.java → INSERT INTO bookings ...
   HistoryDAO.java → INSERT INTO booking_history ...
   
5. DATABASE:
   MySQL executes INSERT statements
   Returns success/failure
   
6. BACK TO USER:
   Success message displayed
   Guest ID shown (e.g., CUS001)
   Hall display refreshed
```

## Database Relationships

```
┌──────────────┐
│    guests    │
│──────────────│
│ guest_id (PK)│◄──┐
│ guest_name   │   │
│ phone_number │   │ FK
│ email        │   │
└──────────────┘   │
                   │
┌──────────────┐   │
│   bookings   │   │
│──────────────│   │
│ booking_id   │   │
│ guest_id (FK)│───┘
│ room_id (FK) │───┐
│ session      │   │
│ check_in_date│   │ FK
│ total_amount │   │
└──────────────┘   │
                   │
┌──────────────┐   │
│    rooms     │   │
│──────────────│   │
│ room_id (PK) │◄──┘
│ floor_number │
│ room_number  │
│ room_type    │
│ price        │
└──────────────┘

┌──────────────────┐
│ booking_history  │
│──────────────────│
│ history_id (PK)  │
│ action_type      │
│ guest_name       │
│ guest_id         │
│ room_info        │
│ description      │
└──────────────────┘
```

## Key Design Patterns

### 1. MVC Pattern
- **Model**: Data entities (Guest, Room, Booking)
- **View**: Swing GUI panels
- **Controller**: Business logic coordinator

### 2. DAO Pattern
- Separates data access from business logic
- Each entity has its own DAO
- Single responsibility principle

### 3. Singleton Pattern (DatabaseConnection)
- One database connection shared across app
- Efficient resource management

### 4. Factory Pattern (GuestDAO.generateGuestId)
- Centralized ID generation
- Maintains sequential numbering

## Session Management

```
Hotel has 3 Sessions:
├─ Morning   (Session 1)
├─ Afternoon (Session 2)
└─ Evening   (Session 3)

Each room can be booked independently for each session:
F0R0 → Morning   [Available]
     → Afternoon [Booked by CUS001]
     → Evening   [Available]
```

## Features Comparison with Original Code

| Feature | Original (Console) | New (GUI + DB) |
|---------|-------------------|----------------|
| Storage | Array `Guest[][][]` | MySQL Database |
| UI | System.out.println | Swing JFrame |
| Persistence | Lost on exit | Saved permanently |
| Guest ID | String counter | DB generated |
| Room Display | Text grid | Color-coded panels |
| History | ArrayList | Database table |
| Sessions | Same (3 sessions) | Same (3 sessions) |
| Check-in | Console input | Form with validation |
| Check-out | ID search | ID search + table view |
| Reboot | Clear array | Update DB status |

## Technology Stack

```
┌─────────────────────────────────────┐
│         Application Layer            │
│  Java 8+ with Swing GUI Framework   │
└─────────────────────────────────────┘
              ↕️
┌─────────────────────────────────────┐
│        Connectivity Layer            │
│     JDBC (MySQL Connector/J)        │
└─────────────────────────────────────┘
              ↕️
┌─────────────────────────────────────┐
│         Database Layer               │
│        MySQL 8.0+                    │
└─────────────────────────────────────┘
```

## Benefits of This Architecture

✅ **Separation of Concerns**: Each layer has specific responsibility
✅ **Maintainability**: Easy to modify without affecting other parts
✅ **Scalability**: Can add features without major refactoring
✅ **Testability**: Each component can be tested independently
✅ **Reusability**: DAOs and models can be reused in other projects
✅ **Professional**: Industry-standard design patterns

## Future Extensibility

Want to add features? Here's how:

**Add Payment System:**
```
1. Create Payment.java model
2. Create PaymentDAO.java
3. Add payment methods to BookingController
4. Create PaymentPanel.java in view
5. Add payment table to database
```

**Add Email Notifications:**
```
1. Add EmailService.java in controller
2. Call from BookingController.checkIn()
3. No changes to DAO or Model needed!
```

This is the power of MVC! 🚀
