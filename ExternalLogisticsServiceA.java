package logistics;

public class ExternalLogisticsServiceA {
    public void shipItem(int itemId) {
        System.out.println("ServiceA: ship item #" + itemId);
    }
    public String trackShipment(int shipmentId) {
        return "ServiceA: tracking #" + shipmentId + " — ON_THE_WAY";
    }
}
