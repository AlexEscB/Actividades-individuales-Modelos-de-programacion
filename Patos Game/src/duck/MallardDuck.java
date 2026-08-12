package duck;
// Pato real: vuela con alas y hace quack normal.

import fly.FlyWithWings;
import sound.Quack;

public class MallardDuck extends Duck {

    public MallardDuck() {
        flyBehavior = new FlyWithWings();
        quackBehavior = new Quack();
    }

    @Override
    public void display() {
        System.out.println("Soy un Mallard Duck real");
    }
}
