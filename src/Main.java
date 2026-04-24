public class Main {
    public static void main(String[] args) {
        Car myHybridCar = CarFactory.createCar(EngineType.HYBRID);
        
        System.out.println("--- Starting the Car ---");
        myHybridCar.start();
        
        System.out.println("\n--- Accelerating ---");
        myHybridCar.accelerate(); // 20
        myHybridCar.accelerate(); // 40
        myHybridCar.accelerate(); // 60 
        System.out.println("\n--- Braking ---");
        myHybridCar.brake(); // 40 
    }
}