# 🚀 QUICK START GUIDE - Hotel Booking System

## Step-by-Step Setup (5 Minutes)

### Step 1: Install MySQL (If not installed)
- Download MySQL from: https://dev.mysql.com/downloads/
- Install and remember your root password

### Step 2: Create Database
```bash
# Open MySQL Command Line or MySQL Workbench
mysql -u root -p

# Copy and paste the contents of database/hotel_booking.sql
# Or run:
source /path/to/hotel_booking.sql
```

### Step 3: Download MySQL Connector
- Go to: https://dev.mysql.com/downloads/connector/j/
- Download "Platform Independent" ZIP file
- Extract and find `mysql-connector-java-8.x.x.jar`

### Step 4: Update Database Password
Open: `src/dao/DatabaseConnection.java`
```java
private static final String PASSWORD = ""; // Put your MySQL password here!
```

### Step 5: Setup in IntelliJ IDEA

1. **Create New Project:**
   - File → New → Project
   - Select "Java"
   - Choose JDK 8+
   - Name: HotelBookingSystem

2. **Copy Source Files:**
   - Copy all folders from `src/` to your project's `src/` folder
   - Your structure should look like:
     ```
     HotelBookingSystem/
     └── src/
         ├── model/
         ├── dao/
         ├── controller/
         └── view/
     ```

3. **Add MySQL Connector:**
   - File → Project Structure → Libraries
   - Click "+" → Java
   - Select `mysql-connector-java-8.x.x.jar`
   - Click OK

4. **Run the Application:**
   - Right-click `view/MainFrame.java`
   - Select "Run MainFrame.main()"
   - Done! 🎉

### Step 6: Setup in Eclipse

1. **Create New Java Project:**
   - File → New → Java Project
   - Name: HotelBookingSystem

2. **Copy Source Files:**
   - Copy all package folders into `src/`

3. **Add MySQL Connector:**
   - Right-click project → Properties
   - Java Build Path → Libraries
   - Add External JARs
   - Select `mysql-connector-java-8.x.x.jar`

4. **Run:**
   - Right-click `MainFrame.java` → Run As → Java Application

### Step 7: Setup from Command Line

```bash
# 1. Create directories
mkdir -p HotelBookingSystem/bin
cd HotelBookingSystem

# 2. Copy source files (from the provided folders)

# 3. Download MySQL Connector and place in project root

# 4. Compile
javac -d bin -cp ".:mysql-connector-java-8.x.x.jar" src/**/*.java

# 5. Run
java -cp "bin:mysql-connector-java-8.x.x.jar" view.MainFrame
```

## 🎯 First Time Usage

1. **Start the application** - You'll see the main window with tabs

2. **Check Hall Display:**
   - Go to "Hall Display" tab
   - Select "Morning" session
   - All rooms should show GREEN (Available)

3. **Make First Booking:**
   - Go to "Check In" tab
   - Enter:
     - Name: John Doe
     - Phone: 0123456789
     - Email: john@email.com
     - Floor: 0
     - Room: 0
     - Session: Morning
   - Click "Check In"
   - You'll get Guest ID: CUS001

4. **View the Booking:**
   - Go to "Hall Display" tab
   - Room F0R0 should now be RED (Booked)
   - Go to "Check Out" tab to see booking in table

5. **Check History:**
   - Go to "History" tab
   - You'll see the check-in record

6. **Try Check-Out:**
   - Go to "Check Out" tab
   - Enter Guest ID: CUS001
   - Click "Check Out"
   - Room is now available again!

## 🐛 Troubleshooting

### Error: "Driver not found"
→ MySQL Connector JAR not added properly. Re-add it in project settings.

### Error: "Access denied"
→ Wrong MySQL password in DatabaseConnection.java

### Error: "Database not found"
→ Run the hotel_booking.sql script first

### GUI not showing properly
→ Make sure you're using JDK 8 or higher

## 📱 Contact & Support

For issues or questions:
1. Check README.md for detailed documentation
2. Verify all steps above are completed
3. Check database connection settings

## ✅ Checklist

- [ ] MySQL installed and running
- [ ] Database created from hotel_booking.sql
- [ ] MySQL Connector JAR downloaded
- [ ] Password updated in DatabaseConnection.java
- [ ] Source files copied to project
- [ ] MySQL Connector added to project libraries
- [ ] Project compiles without errors
- [ ] Application runs successfully
- [ ] Can create bookings
- [ ] Can view hall display
- [ ] Can check out guests
- [ ] Can view history

**Ready to book some rooms! 🏨🔥**
