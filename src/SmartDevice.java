

// ABSTRACTION: We use an abstract class. You cannot instantiate a generic "SmartDevice".
public abstract class SmartDevice {

    // ENCAPSULATION & ACCESS MODIFIERS: Fields are private.
    // They can only be accessed via public getters/setters.
    private String deviceId;
    private boolean isOnline;

    // CONSTRUCTOR
    public SmartDevice(String deviceId) {
        this.deviceId = deviceId;
        this.isOnline = true;
    }

    // GETTERS & SETTERS (Encapsulation)
    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public boolean isOnline() {
        return isOnline;
    }

    public void setOnline(boolean online) {
        this.isOnline = online;
    }

    // ABSTRACTION: An abstract method that forces subclasses to implement their own version
    public abstract void showStatus();
}