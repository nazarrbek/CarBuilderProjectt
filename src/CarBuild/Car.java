package CarBuild;

public class Car {
    private final String brand;
    private final String model;
    private final int year;
    private final String color;
    private final double volume;
    private final int mileage;

    public Car(String brand, String model, int year, String color, double volume, int mileage) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.color = color;
        this.volume = volume;
        this.mileage = mileage;
    }

    public static CarBuilder builder() {
        return new CarBuilder();
    }

    public static class CarBuilder {
        private String brand;
        private String model;
        private int year;
        private String color;
        private double volume;
        private int mileage;

        public CarBuilder brand(String brand) {
            this.brand = brand;
            return this;
        }
        public CarBuilder model(String model) {
            this.model = model;
            return this;
        }
        public CarBuilder year(int year) {
            this.year = year;
            return this;
        }
        public CarBuilder color(String color) {
            this.color = color;
            return this;
        }
        public CarBuilder volume(double volume) {
            this.volume = volume;
            return this;
        }
        public CarBuilder mileage(int mileage) {
            this.mileage = mileage;
            return this;
        }
        public Car build() {
            return new Car(brand, model, year, color, volume, mileage);
        }
    }

    @Override
    public String toString() {
        return brand + " " + model + " (" + year + "), " + color +
                ", volume: " + volume + "L, mileage: " + mileage + " km";
    }
}
