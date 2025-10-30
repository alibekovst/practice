package logistics;

public class DeliveryServiceFactory {
    public static IInternalDeliveryService getService(String type) {
        return switch (type.toLowerCase()) {
            case "a" -> new LogisticsAdapterA();
            case "b" -> new LogisticsAdapterB();
            default -> new InternalDeliveryService();
        };
    }
}
