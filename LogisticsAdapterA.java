package logistics;

public class LogisticsAdapterA implements IInternalDeliveryService {
    private final ExternalLogisticsServiceA service = new ExternalLogisticsServiceA();

    @Override
    public void deliverOrder(String orderId) {
        // перевод String → int (как требует A)
        service.shipItem(Integer.parseInt(orderId));
    }

    @Override
    public String getDeliveryStatus(String orderId) {
        return service.trackShipment(Integer.parseInt(orderId));
    }
}
