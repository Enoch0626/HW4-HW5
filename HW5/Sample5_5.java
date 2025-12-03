package HW5;

// Version 1: Handling with try-catch
class Sample5_5 {
    public static void main(String[] args) {
        Car car1 = new Car();
        try {
            car1.setCar(1234, -10.0);
        } catch (CarException e) {
            System.out.println("拋出" + e + "了");
        }
        car1.show();
    }
}

// Version 2: Declaring throws in main (stops execution on error) [cite: 1010]
/*
 * class Sample5_5 {
 * public static void main(String[] args) throws CarException {
 * Car car1 = new Car();
 * car1.setCar(1234, -10.0); // Program will crash here and print stack trace
 * car1.show();
 * }
 * }
 */
