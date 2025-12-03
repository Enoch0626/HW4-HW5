package HW5;

// CarException.java
class CarException extends Exception {
    // Custom exception class
}

// Car.java
class Car {
    private int num;
    private double gas;

    public Car() {
        num = 0;
        gas = 0.0;
        System.out.println("已生產了汽車");
    }

    // Declaring that this method might throw CarException
    public void setCar(int n, double g) throws CarException {
        if (g < 0) {
            CarException e = new CarException();
            throw e; // Throwing the exception
        } else {
            num = n;
            gas = g;
            System.out.println("將車號設為" + num + ",汽油量設為" + gas);
        }
    }

    public void show() {
        System.out.println("車號是" + num);
        System.out.println("汽油量是" + gas);
    }
}