package sound;
// Implementación de QuackBehavior: graznido normal de un pato real.
public class Quack implements QuackBehavior {
    @Override
    public void quack() {
        System.out.println("Quack!");
    }
}
