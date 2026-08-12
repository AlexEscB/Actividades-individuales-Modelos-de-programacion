package fly;
// Implementación de FlyBehavior: el pato no puede volar.
public class FlyNoWay implements FlyBehavior {
    @Override
    public void fly() {
        System.out.println("No puedo volar...");
    }
}
