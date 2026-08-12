package fly;
// Implementación de FlyBehavior: el pato vuela usando sus alas.
public class FlyWithWings implements FlyBehavior {
    @Override
    public void fly() {
        System.out.println("Estoy volando con mis alas!");
    }
}
