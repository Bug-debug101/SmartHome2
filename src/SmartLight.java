
// INHERITANCE: extends keyword used
public class SmartLight extends SmartDevice {
    private int brightness;

    public SmartLight(String deviceId, int brightness) {
        super(deviceId);
        setBrightness(brightness); // Use setter to enforce validation rules
    }

    // ENCAPSULATION & DATA VALIDATION
    public int getBrightness() {
        return brightness;
    }

    public void setBrightness(int brightness) {
        // We throw an exception here, which we will catch in our Main class
        if (brightness < 0 || brightness > 100) {
            throw new IllegalArgumentException("Brightness must be between 0 and 100.");
        }
        this.brightness = brightness;
    }

    // METHOD OVERRIDING
    @Override
    public void showStatus() {
        String status = isOnline() ? "Online" : "Offline";
        System.out.println("[💡 Light] " + getDeviceId() + " | Status: " + status + " | Brightness: " + brightness + "%");
    }
}
