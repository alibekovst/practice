package logistics;

public class MainLogistics {
    public static void main(String[] args) {
        IInternalDeliveryService s1 = DeliveryServiceFactory.getService("a");
        s1.deliverOrder("101");
        System.out.println(s1.getDeliveryStatus("101"));

        IInternalDeliveryService s2 = DeliveryServiceFactory.getService("b");
        s2.deliverOrder("ZX-55");
        System.out.println(s2.getDeliveryStatus("ZX-55"));

        IInternalDeliveryService s3 = DeliveryServiceFactory.getService("internal");
        s3.deliverOrder("2025");
        System.out.println(s3.getDeliveryStatus("2025"));
    }
}
