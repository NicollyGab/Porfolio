public class Vehicle {
    private int id;
    private String brand;
    private String model;
    private int year;
    private String color;
    private double price;
    private double mileage;
    private String status; // "available" or "sold"

    public Vehicle(int id, String brand, String model, int year, String color, double price, double mileage, String status) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.color = color;
        this.price = price;
        this.mileage = mileage;
        this.status = status;
    }

    public int getId() { return id; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public String getColor() { return color; }
    public double getPrice() { return price; }
    public double getMileage() { return mileage; }
    public String getStatus() { return status; }

    public void setPrice(double price) { this.price = price; }
    public void setMileage(double mileage) { this.mileage = mileage; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return id + " | " + brand + " | " + model + " | " + year + " | " + color + " | R$ " + price + " | km:" + mileage + " | " + status;
    }
}