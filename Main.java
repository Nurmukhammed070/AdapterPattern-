public class Main {
    public static void main(String[] args) {
        Charger usbCharger = new UsbCharger();
        usbCharger.chargePhone();

        Charger typeCCharger = new TypeCAdapter(new TypeCCharger());
        typeCCharger.chargePhone();
    }
}