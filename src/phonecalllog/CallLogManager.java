package phonecalllog;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.*;

public class CallLogManager extends Call {
    private List<Call> callList;

    public CallLogManager() {
        super("System", "0000000000", 0, LocalDateTime.now(), false);
        callList = new ArrayList<>();
        createTableIfNotExists();
        loadFromDatabase();
    }



    public void addCall(Call call) {
        callList.add(call);
        saveToDatabase(call);
        System.out.println("Call added successfully!");
        if (call.isEmergency())
            System.out.println("ALERT: Emergency Contact!");
    }



    public void viewCalls() {
        if (callList.isEmpty()) {
            System.out.println("No call records found.");
            return;
        }
        System.out.println("\n Call Logs:");
        for (Call c : callList) {
            c.displayCallInfo();
        }
    }


    public void updateCall(String oldNumber, String newNumber) {
        for (Call c : callList) {
            if (c.getPhoneNumber().equals(oldNumber)) {
                c.setPhoneNumber(newNumber);
                updateDatabase(oldNumber, newNumber);
                System.out.println("Number updated successfully for " + c.getCallerName());
                return;
            }
        }
        System.out.println(" No record found with number: " + oldNumber);
    }


    public void deleteCall(String number) {
        Iterator<Call> iterator = callList.iterator();
        while (iterator.hasNext()) {
            Call c = iterator.next();
            if (c.getPhoneNumber().equals(number)) {
                iterator.remove();
                deleteFromDatabase(number);
                System.out.println("Call deleted successfully!");
                return;
            }
        }
        System.out.println("No record found with number: " + number);
    }



    public void searchCall(String keyword) {
        boolean found = false;
        for (Call c : callList) {
            if (c.getCallerName().equalsIgnoreCase(keyword) || c.getPhoneNumber().equals(keyword)) {
                c.displayCallInfo();
                found = true;
            }
        }
        if (!found) System.out.println("No matching record found.");
    }


    public void sortCallsByDuration() {
        callList.sort(Comparator.comparingInt(Call::getCallDuration).reversed());
        System.out.println(" Calls sorted by duration (longest first).");
    }


    public void sortCallsByDate() {
        callList.sort(Comparator.comparing(Call::getCallDate).reversed());
        System.out.println("Calls sorted by date (newest first).");
    }


    public void showAnalytics() {
        if (callList.isEmpty()) {
            System.out.println("No data available for analytics.");
            return;
        }

        int totalCalls = callList.size();
        int totalDuration = callList.stream().mapToInt(Call::getCallDuration).sum();
        long emergencyCalls = callList.stream().filter(Call::isEmergency).count();

        System.out.println("\nCall Analytics Report:");
        System.out.println("Total Calls: " + totalCalls);
        System.out.println("Total Duration: " + totalDuration + " seconds");
        System.out.println("Emergency Calls: " + emergencyCalls);
        System.out.println("---------------------------");
    }

    private void saveToDatabase(Call call) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO call_logs (caller_name, phone_number, duration, call_date, is_emergency) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, call.getCallerName());
            ps.setString(2, call.getPhoneNumber());
            ps.setInt(3, call.getCallDuration());
            ps.setTimestamp(4, Timestamp.valueOf(call.getCallDate()));
            ps.setBoolean(5, call.isEmergency());
            ps.executeUpdate();
            System.out.println("Call saved to database successfully!");
        } catch (SQLException e) {
            System.out.println("Error saving to DB: " + e.getMessage());
        }
    }

    private void loadFromDatabase() {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM call_logs";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Call c = new Call(
                        rs.getString("caller_name"),
                        rs.getString("phone_number"),
                        rs.getInt("duration"),
                        rs.getTimestamp("call_date").toLocalDateTime(),
                        rs.getBoolean("is_emergency")
                );
                callList.add(c);
            }
            System.out.println("Loaded " + callList.size() + " calls from backup.");
        } catch (SQLException e) {
            System.out.println("Error loading from DB: " + e.getMessage());
        }
    }

    // 🛠️ Update Number in Database
    private void updateDatabase(String oldNumber, String newNumber) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "UPDATE call_logs SET phone_number = ? WHERE phone_number = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, newNumber);
            ps.setString(2, oldNumber);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error updating DB: " + e.getMessage());
        }
    }

    private void deleteFromDatabase(String number) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "DELETE FROM call_logs WHERE phone_number = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, number);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error deleting from DB: " + e.getMessage());
        }
    }

    private void createTableIfNotExists() {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = """
                CREATE TABLE IF NOT EXISTS call_logs (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    caller_name VARCHAR(100),
                    phone_number VARCHAR(20),
                    duration INT,
                    call_date DATETIME,
                    is_emergency BOOLEAN
                );
            """;
            Statement stmt = conn.createStatement();
            stmt.executeUpdate(sql);
        } catch (SQLException e) {
            System.out.println("Error creating table: " + e.getMessage());
        }
    }
}
