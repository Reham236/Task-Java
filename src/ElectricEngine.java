public class ElectricEngine implements Engine {
    public void start() { System.out.println("Electric Engine: Silent start..."); }
    public void stop() { System.out.println("Electric Engine: Power off."); }
    public void setSpeed(int speed) { System.out.println("Electric Engine speed set to: " + speed); }
}