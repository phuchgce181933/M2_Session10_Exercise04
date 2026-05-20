public class Main {

    public static void main(String[] args) {

        // Tạo object
        Car car = new Car();

        // Gọi accelerate mặc định
        car.accelerate();
        car.printStatus();

        System.out.println();

        // Gọi accelerate với speed
        car.accelerate(20);
        car.printStatus();

        System.out.println();

        // Gọi accelerate với speed và seconds
        car.accelerate(10, 2);
        car.printStatus();
    }
}