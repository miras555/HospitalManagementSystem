public class AppointmentDetails {
    private final String date;
    private final String time;
    private final String room;
    public AppointmentDetails(String date, String time, String room) {
        this.date = nonblank(date); this.time = nonblank(time); this.room = nonblank(room);
    }
    private String nonblank(String value) { return value == null || value.isBlank() ? "Not assigned" : value.trim(); }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public String getRoom() { return room; }
    @Override public String toString() { return "date=" + date + ", time=" + time + ", room=" + room; }
}
