package car.main;

public class Car {
	private final int id;
    private final String model;
    private final double pricePerDay;
    private boolean available;
    private String rentDate;
    private String returnDate;
    private double totalPrice;

    public Car(int id, String model, double pricePerDay) {
        this.id = id;
        this.model = model;
        this.pricePerDay = pricePerDay;
        this.available = true;
    }

    public int getId() { return id; }
    public String getModel() { return model; }
    public double getPricePerDay() { return pricePerDay; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    public String getRentDate() { return rentDate; }
    public void setRentDate(String rentDate) { this.rentDate = rentDate; }
    public String getReturnDate() { return returnDate; }
    public void setReturnDate(String returnDate) { this.returnDate = returnDate; }
    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }

    @Override
    public String toString() {
        return String.format(
            "%d: %s - ₹%.2f/day - %s",
            id, model, pricePerDay, available ? "Available" : "Rented"
        );
    }
}
