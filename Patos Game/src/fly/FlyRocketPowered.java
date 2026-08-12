package fly;
// Implementación de FlyBehavior: el pato vuela propulsado por un cohete.
// Corresponde al "Nuevo requisito" de las diapositivas.
public class FlyRocketPowered implements FlyBehavior {
    @Override
    public void fly() {
        System.out.println("Estoy volando con propulsión de cohete!");
    }
}
