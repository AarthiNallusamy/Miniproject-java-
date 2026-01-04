package phonecalllog;

import java.time.LocalDateTime;

public class Call {
    private String callerName;
    private String phoneNumber;
    private int callDuration;
    private LocalDateTime callDate;
    private boolean isEmergency;

    public Call(String callerName, String phoneNumber, int callDuration, LocalDateTime callDate, boolean isEmergency) {
        this.callerName = callerName;
        this.phoneNumber = phoneNumber;
        this.callDuration = callDuration;
        this.callDate = callDate;
        this.isEmergency = isEmergency;
    }

    public String getCallerName() { return callerName; }
    public String getPhoneNumber() { return phoneNumber; }
    public int getCallDuration() { return callDuration; }
    public LocalDateTime getCallDate() { return callDate; }
    public boolean isEmergency() { return isEmergency; }

    public void setCallDuration(int callDuration) { this.callDuration = callDuration; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public void displayCallInfo() {
        System.out.println("Name: " + callerName);
        System.out.println("Number: " + phoneNumber);
        System.out.println("Duration: " + callDuration + " seconds");
        System.out.println("Date: " + callDate);
        if (isEmergency)
            System.out.println(" Emergency Contact Detected!");
        System.out.println("---------------------------");
    }
}
