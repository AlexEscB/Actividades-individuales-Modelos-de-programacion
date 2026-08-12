// Programa principal: prueba la implementación con cada tipo de pato
// y demuestra el cambio de comportamiento en tiempo de ejecución.

//Alejandro Escobar Barrios - 20251020094

import duck.DecoyDuck;
import duck.Duck;
import duck.MallardDuck;
import duck.RubberDuck;
import fly.FlyRocketPowered;

public class DuckSimulator {
    public static void main(String[] args) {

        System.out.println("=== MallardDuck ===");
        Duck mallard = new MallardDuck();
        mallard.display();
        mallard.performQuack();
        mallard.performFly();

        System.out.println("\n=== RubberDuck ===");
        Duck rubberDuck = new RubberDuck();
        rubberDuck.display();
        rubberDuck.performQuack();
        rubberDuck.performFly();

        System.out.println("\n=== DecoyDuck ===");
        Duck decoyDuck = new DecoyDuck();
        decoyDuck.display();
        decoyDuck.performQuack();
        decoyDuck.performFly();

        // Ejercicio: cambiar el comportamiento de un pato en tiempo de ejecución.
        // El DecoyDuck por defecto no vuela; le asignamos FlyRocketPowered.
        System.out.println("\n=== DecoyDuck con nuevo comportamiento de vuelo (FlyRocketPowered) ===");
        decoyDuck.setFlyBehavior(new FlyRocketPowered());
        decoyDuck.performFly(); // nuevo comportamiento
    }
}
