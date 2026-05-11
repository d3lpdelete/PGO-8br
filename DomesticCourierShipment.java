public class DomesticCourierShipment extends ShipmentOrder{
    private double packageWeightKg;
    private boolean weekendDelivery;

    public DomesticCourierShipment(int orderNumber, String customerName, double distanceKm, double baseFee, boolean insured, double lastCalculatedPrice, double packageWeightKg, boolean weekendDelivery){
        super(orderNumber, customerName, distanceKm, baseFee, insured, lastCalculatedPrice);
        this.packageWeightKg = packageWeightKg;
        this.weekendDelivery = weekendDelivery;
    }


    @Override
    protected double calculateBasePrice() {
        return (getBaseFee() + getDistanceKm() * 1.2);
    }

    @Override
    protected double calculateAdditionalFee() {
        if(weekendDelivery) {
            return getPackageWeightKg() * 4 + 25;
        }
        return getPackageWeightKg() * 4;
    }

    @Override
    public String getShipmentType() {
        return "Domestic courier";
    }

    public double getPackageWeightKg() {
        return packageWeightKg;
    }

    public void setPackageWeightKg(double packageWeightKg) {
        this.packageWeightKg = packageWeightKg;
    }

    public boolean isWeekendDelivery() {
        return weekendDelivery;
    }

    public void setWeekendDelivery(boolean weekendDelivery) {
        this.weekendDelivery = weekendDelivery;
    }

    @Override
    protected double applyBusinessDiscount(double price){
        if(getDistanceKm() >= 300){
            setLastCalculatedPrice(getLastCalculatedPrice() * 0.95);
        }
        return getLastCalculatedPrice();
    }
}
 