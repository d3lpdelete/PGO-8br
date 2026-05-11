public class InternationalShipment extends ShipmentOrder {
    private String destinationCountry;
    private boolean customsDocumentsRequired;
    private boolean expressDelivery;

    public InternationalShipment(String orderNumber, String customerName, double distanceKm, double baseFee, boolean insured, String destinationCountry, boolean customsDocumentsRequired, boolean expressDelivery) {
        super(orderNumber, customerName, distanceKm, baseFee, insured);
        this.destinationCountry = destinationCountry;
        this.customsDocumentsRequired = customsDocumentsRequired;
        this.expressDelivery = expressDelivery;
    }

    @Override
    protected double calculateBasePrice() {
        return getBaseFee() + getDistanceKm() * 2.10;
    }

    @Override
    protected double calculateAdditionalFee() {
        double fee = 0;
        if (customsDocumentsRequired) {
            fee += 45;
        }
        if (expressDelivery) {
            fee += 80;
        }
        return fee;
    }

    @Override
    public String getShipmentType() {
        return "International";
    }

    @Override
    protected void validateSpecificRules() {
        if (destinationCountry == null || destinationCountry.isEmpty()) {
            throw new IllegalArgumentException("Destination country cannot be empty");
        }
    }

    @Override
    protected double applyBusinessDiscount(double price) {
        if (!expressDelivery && getDistanceKm() > 1000) {
            return price * 0.97;  // 3% discount
        }
        return price;
    }

    public String getDestinationCountry() {
        return destinationCountry;
    }

    public void setDestinationCountry(String destinationCountry) {
        this.destinationCountry = destinationCountry;
    }

    public boolean isCustomsDocumentsRequired() {
        return customsDocumentsRequired;
    }

    public void setCustomsDocumentsRequired(boolean customsDocumentsRequired) {
        this.customsDocumentsRequired = customsDocumentsRequired;
    }

    public boolean isExpressDelivery() {
        return expressDelivery;
    }

    public void setExpressDelivery(boolean expressDelivery) {
        this.expressDelivery = expressDelivery;
    }
}