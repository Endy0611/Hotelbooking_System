package model;

import java.sql.Timestamp;

public class BookingHistory {
    private int historyId;
    private String actionType;
    private String guestName;
    private String guestId;
    private String roomInfo;
    private String session;
    private Timestamp actionTime;
    private String description;

    // Constructors
    public BookingHistory() {}

    public BookingHistory(String actionType, String guestName, String guestId, 
                         String roomInfo, String session, String description) {
        this.actionType = actionType;
        this.guestName = guestName;
        this.guestId = guestId;
        this.roomInfo = roomInfo;
        this.session = session;
        this.description = description;
    }

    // Getters and Setters
    public int getHistoryId() {
        return historyId;
    }

    public void setHistoryId(int historyId) {
        this.historyId = historyId;
    }

    public String getActionType() {
        return actionType;
    }

    public void setActionType(String actionType) {
        this.actionType = actionType;
    }

    public String getGuestName() {
        return guestName;
    }

    public void setGuestName(String guestName) {
        this.guestName = guestName;
    }

    public String getGuestId() {
        return guestId;
    }

    public void setGuestId(String guestId) {
        this.guestId = guestId;
    }

    public String getRoomInfo() {
        return roomInfo;
    }

    public void setRoomInfo(String roomInfo) {
        this.roomInfo = roomInfo;
    }

    public String getSession() {
        return session;
    }

    public void setSession(String session) {
        this.session = session;
    }

    public Timestamp getActionTime() {
        return actionTime;
    }

    public void setActionTime(Timestamp actionTime) {
        this.actionTime = actionTime;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return actionTime + " - " + description;
    }
}
