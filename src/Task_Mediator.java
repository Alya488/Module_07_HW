import java.util.*;

interface IMediator {
    void sendMessage(String msg, User sender);
    void sendPrivateMessage(String msg, String to, User sender);
    void addUser(User user);
}

abstract class User {
    protected IMediator mediator;
    protected String name;

    public User(IMediator m, String name) {
        this.mediator = m;
        this.name = name;
    }

    public abstract void send(String msg);
    public abstract void sendPrivate(String msg, String toUser);
    public abstract void receive(String msg, String from);
    public String getName() { return name; }
}

class ChatRoom implements IMediator {
    private List<User> users = new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
        System.out.println(user.getName() + " on");
    }

    public void sendMessage(String msg, User sender) {
        if (!users.contains(sender)) {
            System.out.println("Error");
            return;
        }
        for (User u : users) {
            if (u != sender) u.receive(msg, sender.getName());
        }
    }

    public void sendPrivateMessage(String msg, String to, User sender) {
        if (!users.contains(sender)) return;
        for (User u : users) {
            if (u.getName().equals(to)) {
                u.receive("Private" + msg, sender.getName());
                return;
            }
        }
    }
}

class Avenger extends User {
    public Avenger(IMediator m, String name) { super(m, name); }

    @Override
    public void send(String msg) {
        mediator.sendMessage(msg, this);
    }

    @Override
    public void sendPrivate(String msg, String to) {
        mediator.sendPrivateMessage(msg, to, this);
    }

    @Override
    public void receive(String msg, String from) {
        System.out.println(name + from + msg);
    }
}

public class Task_Mediator {
    public static void main(String[] args) {
        IMediator jarvis = new ChatRoom();

        User tony = new Avenger(jarvis, "Тони Старк");
        User peter = new Avenger(jarvis, "Питер Паркер");
        User strange = new Avenger(jarvis, "Доктор Стрэндж");

        jarvis.addUser(tony);
        jarvis.addUser(peter);
        jarvis.addUser(strange);
        

        tony.send("Поэтому мы на летающем пончике в миллиардах км от Земли без подстраховки");
        peter.send("Я подстраховка!");
        tony.sendPrivate("Нет, ты безбилетник. Не перебивай взрослых", "Питер Паркер");
        strange.send("Простите я не уловил суть ваших отношений. Он что ваш стажёр?");
    }
}