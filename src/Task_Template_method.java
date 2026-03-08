import java.util.Scanner;

abstract class Beverage {
    public final void prepareRecipe() {
        boil();
        brew();
        pour();
        if (addStuff()) {
            addCondiments();
        }
    }

    private void boil() { System.out.println("Boiling water"); }
    private void pour() { System.out.println("Pouring into cup"); }

    protected abstract void brew();
    protected abstract void addCondiments();

    protected boolean addStuff() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Add condiments?");
            String res = sc.nextLine().toLowerCase();
            if (res.equals("y")) return true;
            if (res.equals("n")) return false;
            System.out.println("Error");
        }
    }
}

class Tea extends Beverage {
    protected void brew() { System.out.println("Steeping tea"); }
    protected void addCondiments() { System.out.println("Adding lemon"); }
}

class Coffee extends Beverage {
    protected void brew() { System.out.println("Dripping coffee"); }
    protected void addCondiments() { System.out.println("Adding sugar and milk"); }
}

class HotChocolate extends Beverage {
    protected void brew() { System.out.println("Mixing chocolate"); }
    protected void addCondiments() { System.out.println("Adding marshmallows"); }
}

public class Task_Template_method {
    public static void main(String[] args) {
        System.out.println("Making Tea");
        Beverage t = new Tea();
        t.prepareRecipe();

        System.out.println("\nMaking Coffee");
        Beverage c = new Coffee();
        c.prepareRecipe();

        System.out.println("\nMaking Chocolate");
        Beverage h = new HotChocolate();
        h.prepareRecipe();
    }
}
