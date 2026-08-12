package sound;
// Implementación de QuackBehavior: chillido característico de un pato de goma.

public class Squeak implements QuackBehavior {
    @Override
    public void quack() {
        System.out.println("Squeak!");
    }
}
