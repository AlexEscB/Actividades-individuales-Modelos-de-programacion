package duck;
// Pato de goma: no puede volar y hace squeak en vez de quack.

import fly.FlyNoWay;
import sound.Squeak;

public class RubberDuck extends Duck {

    public RubberDuck() {
        flyBehavior = new FlyNoWay();
        quackBehavior = new Squeak();
    }

    @Override
    public void display() {
        System.out.println("Soy un pato de goma (Rubber Duck)");
    }
}
