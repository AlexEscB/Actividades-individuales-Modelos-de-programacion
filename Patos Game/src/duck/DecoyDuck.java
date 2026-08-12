package duck;
// Pato señuelo (decorativo): no vuela y no hace ningún sonido.

import fly.FlyNoWay;
import sound.MuteQuack;

public class DecoyDuck extends Duck {

    public DecoyDuck() {
        flyBehavior = new FlyNoWay();
        quackBehavior = new MuteQuack();
    }

    @Override
    public void display() {
        System.out.println("Soy un pato señuelo (Decoy Duck)");
    }
}
