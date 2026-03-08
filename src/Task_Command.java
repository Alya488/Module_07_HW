import java.util.Stack;

interface ICommand {
    void execute();
    void undo();
}

class Light {
    public void on() { System.out.println("Light on"); }
    public void off() { System.out.println("Light off"); }
}

class Door {
    public void open() { System.out.println("Door open"); }
    public void close() { System.out.println("Door close"); }
}

class Thermostat {
    private int temp = 20;
    public void setTemperature(int t) {
        temp = t;
        System.out.println("Temperature" + temp);
    }
    public int getTemperature() { return temp; }
}

class LightOnCommand implements ICommand {
    private Light light;
    public LightOnCommand(Light light) { this.light = light; }
    public void execute() { light.on(); }
    public void undo() { light.off(); }
}

class DoorOpenCommand implements ICommand {
    private Door door;
    public DoorOpenCommand(Door door) { this.door = door; }
    public void execute() { door.open(); }
    public void undo() { door.close(); }
}

class TempChangeCommand implements ICommand {
    private Thermostat thermostat;
    private int prevTemp;
    private int newTemp;
    public TempChangeCommand(Thermostat t, int newT) {
        this.thermostat = t;
        this.newTemp = newT;
    }
    public void execute() {
        prevTemp = thermostat.getTemperature();
        thermostat.setTemperature(newTemp);
    }
    public void undo() { thermostat.setTemperature(prevTemp); }
}

class RemoteControl {
    private Stack<ICommand> history = new Stack<>();

    public void submit(ICommand command) {
        command.execute();
        history.push(command);
    }

    public void undo() {
        if (!history.isEmpty()) {
            ICommand command = history.pop();
            command.undo();
        } else {
            System.out.println("Error");
        }
    }
}

public class Task_Command  {
    public static void main(String[] args) {
        RemoteControl remote = new RemoteControl();
        Light lamp = new Light();
        Thermostat term = new Thermostat();

        remote.submit(new LightOnCommand(lamp));
        remote.submit(new TempChangeCommand(term, 25));

        remote.undo();
        remote.undo();
        remote.undo();
    }
}