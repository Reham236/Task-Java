public class HybridEngine implements Engine {
    private Engine gasEngine = new GasEngine();
    private Engine electricEngine = new ElectricEngine();
    private Engine operatingEngine;
    private int speed = 0;

    public void start() {
        operatingEngine = electricEngine;
        electricEngine.start();
    }

    public void setSpeed(int speed) {
       
        if (speed > 50 && this.speed <= 50) {
            System.out.println("--- Switching to Gas Engine ---");
            gasEngine.start();
            electricEngine.stop();
            operatingEngine = gasEngine;
        } 
        
        else if (speed <= 50 && this.speed > 50) {
            System.out.println("--- Switching to Electric Engine ---");
            electricEngine.start();
            gasEngine.stop();
            operatingEngine = electricEngine;
        }
        this.speed = speed;
        if (operatingEngine != null) operatingEngine.setSpeed(speed);
    }

    public void stop() {
        if (operatingEngine != null) operatingEngine.stop();
    }
}