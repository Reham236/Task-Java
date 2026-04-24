 public class GasEngine implements Engine {
    public void start() { System.out.println("Gas Engine: Vroom! Started."); }
    public void stop() { System.out.println("Gas Engine: Stopped."); }
    public void setSpeed(int speed) { System.out.println("Gas Engine speed set to: " + speed); }

}
