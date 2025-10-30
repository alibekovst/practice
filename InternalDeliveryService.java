package logistics;

public class InternalDeliveryService implements IInternalDeliveryService {
    @Override
    public void deliverOrder(String orderId) {
        System.out.println("Внутренняя служба: оформлена доставка заказа " + orderId);
    }

    @Override
    public String getDeliveryStatus(String orderId) {
        return "Внутренняя служба: статус заказа " + orderId + " — в пути";
    }
}
