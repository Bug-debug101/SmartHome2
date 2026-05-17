

public class SmartThermostat extends SmartDevice {
    private double temperature;

    public SmartThermostat(String deviceId, double temperature) {
        super(deviceId);
        this.temperature = temperature;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    // METHOD OVERRIDING
    @Override
    public void showStatus() {
        String status = isOnline() ? "Online" : "Offline";
        System.out.println("[🌡️ Thermostat] " + getDeviceId() + " | Status: " + status + " | Temp: " + temperature + "°F");
    }
}
