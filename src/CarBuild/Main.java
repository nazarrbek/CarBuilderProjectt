package CarBuild;

public class Main {
    public static void main(String[] args) {
        Car car = Car.builder()
                .brand("BMW")
                .model("X5")
                .year(2015)
                .color("Black")
                .volume(4.4)
                .mileage(45785)
                .build();
        Car car2 = Car.builder().brand("Toyota").build();
        System.out.println(car2);
    }
}
