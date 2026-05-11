public abstract class ShipmentOrder implements SummaryPrintable{
    private int orderNumber;
    private String customerName;
    private double distanceKm;
    private double baseFee;
    private boolean insured;
    private double lastCalculatedPrice;

    public ShipmentOrder(int orderNumber, String customerName, double distanceKm, double baseFee, boolean insured, double lastCalculatedPrice){
        this.orderNumber = orderNumber;
        this.customerName = customerName;
        this.distanceKm = distanceKm;
        this.baseFee = baseFee;
        this.insured = insured;
        this.lastCalculatedPrice = lastCalculatedPrice;
    }

    public int getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(int orderNumber) {
        this.orderNumber = orderNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public void setDistanceKm(double distanceKm) {
        this.distanceKm = distanceKm;
    }

    public double getBaseFee() {
        return baseFee;
    }

    public void setBaseFee(double baseFee) {
        this.baseFee = baseFee;
    }

    public boolean isInsured() {
        return insured;
    }

    public void setInsured(boolean insured) {
        this.insured = insured;
    }

    public double getLastCalculatedPrice() {
        return lastCalculatedPrice;
    }

    public void setLastCalculatedPrice(double lastCalculatedPrice) {
        this.lastCalculatedPrice = lastCalculatedPrice;
    }

    private void validateOrder(){
        if(customerName.isEmpty() || distanceKm <= 0) System.out.println("error");
    }

    protected void validateSpecificRules(){

    }

    private double applyInsurance(double price){
        if(insured){
            price += 0.07 * price;
        }
        return price;
    }

    protected double applyBusinessDiscount(double price){
        return price;
    }

    private void printProcessingResult(){
        System.out.println("information after processing");
    }

    @Override
    public String buildSummaryLine(){
        String out = "" + orderNumber + ", " + customerName + ", " + lastCalculatedPrice;
        return out;
    }

    public final void processOrder() {
        validateOrder();
        validateSpecificRules();

        double price = calculateBasePrice();
        price += calculateAdditionalFee();
        price = applyInsurance(price);
        price = applyBusinessDiscount(price);

        lastCalculatedPrice = price;
        printProcessingResult();
    }

    protected abstract double calculateBasePrice();
    protected abstract double calculateAdditionalFee();
    public abstract String getShipmentType();
}