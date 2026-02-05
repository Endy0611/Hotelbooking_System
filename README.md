# 🏨 Hotel Booking System

A complete Hotel Booking Management System built with **Java Swing**, **JDBC**, and **MVC Pattern**.

## 📋 Features

- ✅ **Check-In Management** - Book rooms for guests with session selection
- ❌ **Check-Out Management** - Process guest checkouts
- 🏠 **Hall Display** - Visual representation of room availability
- 📜 **Booking History** - Track all booking activities
- 🔄 **Session Reboot** - Clear all bookings for a specific session
- 💾 **Database Integration** - MySQL database for persistent storage

## 🛠️ Technologies Used

- **Java** (JDK 8 or higher)
- **Swing** (GUI)
- **JDBC** (Database connectivity)
- **MySQL** (Database)
- **MVC Pattern** (Architecture)

## 📁 Project Structure

```
HotelBookingSystem/
├── src/
│   ├── model/
│   │   ├── Guest.java
│   │   ├── Room.java
│   │   ├── Booking.java
│   │   └── BookingHistory.java
│   ├── dao/
│   │   ├── DatabaseConnection.java
│   │   ├── RoomDAO.java
│   │   ├── GuestDAO.java
│   │   ├── BookingDAO.java
│   │   └── HistoryDAO.java
│   ├── controller/
│   │   └── BookingController.java
│   └── view/
│       ├── MainFrame.java
│       ├── CheckInPanel.java
│       ├── CheckOutPanel.java
│       ├── DisplayHallPanel.java
│       └── HistoryPanel.java
└── database/
    └── hotel_booking.sql
```

## 🚀 Setup Instructions

### 1. Prerequisites

- **Java JDK 8+** installed
- **MySQL Server** installed and running
- **MySQL Connector/J** (JDBC Driver) - Download from [MySQL website](https://dev.mysql.com/downloads/connector/j/)

### 2. Database Setup

**Step 1:** Create the database and tables

```bash
# Login to MySQL
mysql -u root -p

# Run the SQL script
mysql> source hotel_booking.sql
```

Or manually execute the SQL file in MySQL Workbench.

**Step 2:** Update database credentials

Open `src/dao/DatabaseConnection.java` and update:

```java
private static final String URL = "jdbc:mysql://localhost:3306/hotel_booking_db";
private static final String USER = "root";
private static final String PASSWORD = "your_password_here"; // Update this!
```

### 3. Add MySQL Connector to Project

**Option A: Using IDE (IntelliJ IDEA / Eclipse)**

1. Download `mysql-connector-java-8.x.x.jar`
2. Right-click project → Properties → Libraries
3. Add External JAR → Select the downloaded JAR file

**Option B: Using Command Line**

```bash
# Compile with classpath
javac -cp ".:mysql-connector-java-8.x.x.jar" -d bin src/**/*.java

# Run with classpath
java -cp "bin:mysql-connector-java-8.x.x.jar" view.MainFrame
```

### 4. Compile and Run

**Using IDE:**
- Simply run `MainFrame.java` (it has the main method)

**Using Command Line:**

```bash
# Create directories
mkdir -p bin

# Compile all files
javac -d bin -cp ".:mysql-connector-java-8.x.x.jar" \
  src/model/*.java \
  src/dao/*.java \
  src/controller/*.java \
  src/view/*.java

# Run the application
java -cp "bin:mysql-connector-java-8.x.x.jar" view.MainFrame
```

## 📖 How to Use

### Check-In Process

1. Go to the **"Check In"** tab
2. Fill in guest details:
   - Guest Name (required)
   - Phone Number (required)
   - Email (optional)
3. Select Floor and Room number
4. Choose Session (Morning/Afternoon/Evening)
5. Click **"Check In"** button
6. Guest ID will be generated automatically (e.g., CUS001)

### Check-Out Process

1. Go to the **"Check Out"** tab
2. Enter the Guest ID (e.g., CUS001)
3. Click **"Search"** to view booking details
4. Click **"Check Out"** to complete checkout
5. The room will be released and available for new bookings

### View Hall Status

1. Go to the **"Hall Display"** tab
2. Select a session from the dropdown
3. View color-coded room status:
   - 🟢 **Green** = Available
   - 🔴 **Red** = Booked

### View History

1. Go to the **"History"** tab
2. Filter by action type (Check-In, Check-Out, Reboot)
3. View all booking activities with timestamps

### Reboot Session

1. Click **"Tools"** menu → **"Reboot Session"**
2. Select the session to reboot
3. Confirm the action
4. All bookings for that session will be cancelled

## 🗄️ Database Schema

### Tables

**1. rooms**
- `room_id` (PK, AUTO_INCREMENT)
- `floor_number`
- `room_number`
- `room_type` (Standard/Deluxe/Suite)
- `price_per_night`
- `status`

**2. guests**
- `guest_id` (PK, e.g., CUS001)
- `guest_name`
- `phone_number`
- `email`
- `created_at`

**3. bookings**
- `booking_id` (PK, AUTO_INCREMENT)
- `guest_id` (FK)
- `room_id` (FK)
- `session` (Morning/Afternoon/Evening)
- `check_in_date`
- `check_out_date`
- `total_amount`
- `booking_status`
- `created_at`

**4. booking_history**
- `history_id` (PK, AUTO_INCREMENT)
- `action_type`
- `guest_name`
- `guest_id`
- `room_info`
- `session`
- `action_time`
- `description`

## 🎨 GUI Screenshots

The application features:
- **Modern Tabbed Interface** with 4 main sections
- **Color-coded Room Display** for easy visualization
- **Data Tables** for bookings and history
- **Form Validation** for user inputs
- **Success/Error Messages** for user feedback

## 🔧 Common Issues & Solutions

### Issue 1: ClassNotFoundException: com.mysql.cj.jdbc.Driver
**Solution:** Make sure MySQL Connector JAR is added to classpath

### Issue 2: SQLException: Access denied
**Solution:** Check username and password in `DatabaseConnection.java`

### Issue 3: Database not found
**Solution:** Run the `hotel_booking.sql` script first

### Issue 4: Connection timeout
**Solution:** Make sure MySQL server is running

## 📝 Key Differences from Movie Hall System

| Feature | Movie Hall | Hotel Booking |
|---------|-----------|---------------|
| Storage | In-memory array | MySQL Database |
| UI | Console | Swing GUI |
| Pattern | Procedural | MVC |
| Guest ID | Auto-increment | Custom format (CUS001) |
| Persistence | Lost on exit | Saved in database |
| Sessions | 3 (Morning/Afternoon/Evening) | Same concept |

## 🚀 Future Enhancements

- [ ] Add payment processing
- [ ] Generate booking receipts (PDF)
- [ ] Email notifications
- [ ] Room service requests
- [ ] Customer loyalty program
- [ ] Reporting and analytics
- [ ] Multi-language support
- [ ] Online booking portal

## 👨‍💻 Author

Created as a conversion from console-based Movie Hall Booking to GUI-based Hotel Booking System using MVC pattern and database integration.

## 📄 License

This project is for educational purposes.

---

**Happy Coding! 🔥**
