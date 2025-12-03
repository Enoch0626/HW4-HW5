package HW5;

class Sample6_5 {
    public static void main(String[] args) {
        Car car1 = new Car("1號車");
        car1.start();

        try {
            car1.join(); // Wait for car1 to finish
        } catch (InterruptedException e) {
        }

        System.out.println("結束main()的處理工作。");
    }
}

class Car extends Thread {
    private String name;

    public Car(String nm) {
        name = nm;
    }

    public void run() {
        for (int i = 0; i < 5; i++) {
            try {
                sleep(1000); // Pause for 1000ms
                System.out.println("正在進行" + name + "的處理工作");
            } catch (InterruptedException e) {
            }
        }
    }
}