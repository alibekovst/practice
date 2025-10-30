package logistics;

public class ExternalLogisticsServiceB {
    public void sendPackage(String packageInfo) {
        System.out.println("ServiceB: send package [" + packageInfo + "]");
    }
    public String checkPackageStatus(String trackingCode) {
        return "ServiceB: status for " + trackingCode + " — DELIVERED";
    }
}
