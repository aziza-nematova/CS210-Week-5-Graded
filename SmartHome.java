public class SmartHome {
    public static void main(String[] args) {

        SmartDevice tv = new SmartDevice("Artel", true);

        Hub<SmartDevice> hub = new Hub<>();
        hub.storeDevice(tv);

        hub.statusReport();
    }
}